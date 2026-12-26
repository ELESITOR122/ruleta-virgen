package ruleta;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.EulerAngle;
import java.util.*;

/** Director: intro, planos de duelo, remate y victoria. */
public final class Cine {
    private static final int[][] ASIENTOS = {{0, -2}, {2, -1}, {2, 1}, {0, 2}, {-2, 1}, {-2, -1}};
    private static final int CAMINAR = 75, CARA = 34, SENTARSE = 40;
    private record Actor(Entity entidad, int asiento) {}
    private record Tarea(long cuando, Runnable accion) {}

    private static final List<Actor> actores = new ArrayList<>();
    private static final List<Tarea> tareas = new ArrayList<>();
    private static ServerCommandSource fuente;
    private static BlockPos centro = BlockPos.ORIGIN;
    private static long reloj, inicio = -1;

    private static List<Entity> con(ServerWorld w, String tag) {
        List<Entity> l = new ArrayList<>();
        for (Entity e : w.iterateEntities()) if (e.getCommandTags().contains(tag)) l.add(e);
        return l;
    }

    private static void plano(MinecraftServer s, ServerPlayerEntity p, String plano, Entity e, Entity otro, String texto) {
        ServerPlayNetworking.send(p, new CinePayload(plano, e == null ? -1 : e.getId(), otro == null ? -1 : otro.getId(), centro, texto));
    }

    private static void todos(String plano, Entity e, Entity otro, String texto) {
        MinecraftServer s = fuente.getServer();
        for (ServerPlayerEntity p : s.getPlayerManager().getPlayerList()) plano(s, p, plano, e, otro, texto);
    }

    private static void fx(Entity e, String tipo) {
        for (ServerPlayerEntity p : fuente.getServer().getPlayerManager().getPlayerList())
            ServerPlayNetworking.send(p, new FxPayload(e.getId(), tipo));
    }

    private static void en(int ticks, Runnable r) {
        tareas.add(new Tarea(reloj + ticks, r));
    }

    public static void orden(ServerCommandSource src, String escena) {
        fuente = src;
        ServerWorld w = src.getWorld();
        List<Entity> marca = con(w, "rv.centro");
        if (!marca.isEmpty()) centro = marca.get(0).getBlockPos();
        List<Entity> tirador = con(w, "rv.tirador"), blanco = con(w, "rv.blanco"), turno = con(w, "rv.turno"), vivos = con(w, "rv.vivo");
        switch (escena) {
            case "intro" -> intro(w, vivos);
            case "stop" -> { tareas.clear(); inicio = -1; actores.forEach(a -> fx(a.entidad(), "nada")); actores.clear(); todos("fin", null, null, ""); }
            case "on", "off" -> { for (ServerPlayerEntity p : src.getServer().getPlayerManager().getPlayerList()) ServerPlayNetworking.send(p, new FxPayload(p.getId(), escena)); }
            case "turno" -> {
                if (turno.isEmpty()) return;
                for (ServerPlayerEntity p : src.getServer().getPlayerManager().getPlayerList())
                    if (p != turno.get(0)) ServerPlayNetworking.send(p, new FxPayload(turno.get(0).getId(), "look"));
            }
            case "duelo" -> {
                if (tirador.isEmpty() || blanco.isEmpty()) return;
                Entity t = tirador.get(0), b = blanco.get(0);
                for (ServerPlayerEntity p : src.getServer().getPlayerManager().getPlayerList()) {
                    if (p == t) continue;
                    if (p == b) ServerPlayNetworking.send(p, new FxPayload(t.getId(), "look"));
                    else plano(src.getServer(), p, t == b ? "cara" : "duelo", t, b, "");
                }
            }
            case "finish" -> {
                if (tirador.isEmpty() || blanco.isEmpty()) return;
                Entity t = tirador.get(0), b = blanco.get(0);
                todos("cara", b, null, "FINISH");
                en(2, () -> fx(t, "aimlong"));
                en(32, () -> todos("final", t, null, "FINISH"));
                en(70, () -> todos("duelo", t, b, ""));
            }
            case "victoria" -> {
                if (vivos.isEmpty()) return;
                todos("final", vivos.get(0), null, "GANADOR\n" + vivos.get(0).getName().getString());
                en(100, () -> todos("fin", null, null, ""));
            }
            default -> { }
        }
    }

    private static void intro(ServerWorld w, List<Entity> vivos) {
        tareas.clear();
        actores.clear();
        ScoreboardObjective obj = w.getScoreboard().getNullableObjective("rv.id");
        if (obj == null) return;
        for (Entity e : vivos) {
            ReadableScoreboardScore s = w.getScoreboard().getScore(e, obj);
            if (s != null && s.getScore() >= 1 && s.getScore() <= 6) actores.add(new Actor(e, s.getScore() - 1));
        }
        actores.sort(Comparator.comparingInt(Actor::asiento));
        inicio = reloj;
        for (Actor a : actores) {
            colocar(a, 0f);
            fx(a.entidad(), "enojado");
            brazos(a.entidad(), true);
        }
        todos("orbita", null, null, "PRESENTEMOS A NUESTROS JUGADORES");
        int t = CAMINAR;
        int n = 1;
        for (Actor a : actores) {
            String texto = "JUGADOR " + (n++) + "\n" + a.entidad().getName().getString();
            en(t, () -> todos("cara", a.entidad(), null, texto));
            t += CARA;
        }
        en(t, () -> {
            todos("general", null, null, "Que empiece el juego");
            actores.forEach(a -> { fx(a.entidad(), "nada"); brazos(a.entidad(), false); });
            inicio = -1;
            fuente.getServer().getCommandManager().executeWithPrefix(fuente.withSilent(), "function ruleta:comenzar");
        });
        en(t + SENTARSE, () -> todos("fin", null, null, ""));
    }

    private static void brazos(Entity e, boolean cruzados) {
        if (!(e instanceof ArmorStandEntity a)) return;
        a.setRightArmRotation(cruzados ? new EulerAngle(-55f, -40f, 0f) : new EulerAngle(-15f, 0f, 10f));
        a.setLeftArmRotation(cruzados ? new EulerAngle(-55f, 40f, 0f) : new EulerAngle(-10f, 0f, -10f));
        a.setHeadRotation(cruzados ? new EulerAngle(12f, 0f, 0f) : new EulerAngle(0f, 0f, 0f));
    }

    /** Camina desde la pared hasta quedar detras de su silla. */
    private static void colocar(Actor a, float avance) {
        int[] s = ASIENTOS[a.asiento()];
        double largo = Math.sqrt(s[0] * s[0] + s[1] * s[1]);
        double r = 4.5 + (largo + 0.8 - 4.5) * avance;
        double x = centro.getX() + 0.5 + s[0] / largo * r;
        double z = centro.getZ() + 0.5 + s[1] / largo * r;
        float yaw = (float) (Math.toDegrees(Math.atan2(centro.getZ() + 0.5 - z, centro.getX() + 0.5 - x)) - 90);
        Entity e = a.entidad();
        if (e instanceof ServerPlayerEntity p) p.networkHandler.requestTeleport(x, centro.getY(), z, yaw, 8f);
        else e.refreshPositionAndAngles(x, centro.getY(), z, yaw, 0f);
        e.setHeadYaw(yaw);
    }

    public static void tick() {
        reloj++;
        if (inicio >= 0) {
            float avance = Math.min(1f, (reloj - inicio) / (float) CAMINAR);
            for (Actor a : actores) if (!a.entidad().isRemoved()) colocar(a, avance);
        }
        List<Tarea> listas = tareas.stream().filter(t -> t.cuando() <= reloj).toList();
        tareas.removeAll(listas);
        listas.forEach(t -> t.accion().run());
    }
}
