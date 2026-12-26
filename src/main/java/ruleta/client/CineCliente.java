package ruleta.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import ruleta.CinePayload;

/** Camara de cine y franjas negras. */
public final class CineCliente {
    public record Toma(Vec3d pos, float yaw, float pitch) {}
    private static CinePayload actual;
    private static long inicio;

    public static void recibir(CinePayload p) {
        actual = p.plano().equals("fin") ? null : p;
        inicio = System.currentTimeMillis();
    }

    private static float t() {
        return (System.currentTimeMillis() - inicio) / 50f;
    }

    public static boolean activa() {
        // cada toma caduca sola
        if (actual != null) {
            float maximo = switch (actual.plano()) { case "duelo" -> 40f; case "cara" -> 46f; case "orbita" -> 85f; case "general" -> 60f; default -> 115f; };
            if (t() > maximo) actual = null;
        }
        return actual != null && MinecraftClient.getInstance().world != null;
    }

    public static Toma toma(float tickDelta) {
        var world = MinecraftClient.getInstance().world;
        Vec3d c = Vec3d.ofBottomCenter(actual.centro());
        Entity e = world.getEntityById(actual.entidad());
        Entity o = world.getEntityById(actual.otro());
        float t = t();
        String plano = actual.plano();
        if (plano.equals("cara") && e != null) {
            Vec3d ojo = ojos(e, tickDelta);
            Vec3d dir = new Vec3d(c.x - ojo.x, 0, c.z - ojo.z).normalize();
            Vec3d lado = new Vec3d(-dir.z, 0, dir.x);
            float p = suave(t / 34f);
            Vec3d cam = ojo.add(dir.multiply(1.8 - 0.8 * p)).add(lado.multiply(0.55 * (1 - p))).add(0, -0.25 + 0.15 * p, 0);
            return mirar(cam, ojo);
        }
        if (plano.equals("duelo") && e != null && o != null) {
            Vec3d a = ojos(e, tickDelta), b = ojos(o, tickDelta);
            Vec3d dir = new Vec3d(b.x - a.x, 0, b.z - a.z).normalize();
            Vec3d lado = new Vec3d(-dir.z, 0, dir.x);
            float p = suave(t / 30f);
            Vec3d desde = a.add(dir.multiply(-0.9)).add(lado.multiply(0.9)).add(0, 0.45, 0);
            Vec3d hasta = b.add(dir.multiply(-1.3)).add(lado.multiply(0.45)).add(0, 0.15, 0);
            return mirar(desde.lerp(hasta, p), a.lerp(b, Math.min(1f, p * 1.6f)));
        }
        if (plano.equals("final") && e != null) {
            Vec3d ojo = ojos(e, tickDelta);
            double ang = Math.atan2(c.z - ojo.z, c.x - ojo.x) - 0.8 + t * 0.022;
            return mirar(ojo.add(Math.cos(ang) * 1.7, -0.45, Math.sin(ang) * 1.7), ojo);
        }
        if (plano.equals("general")) {
            double r = 3.0 - Math.min(1.0, t / 60.0) * 0.5;
            return mirar(c.add(r, 3.2, r), c.add(0, 0.8, 0));
        }
        double ang = 0.6 + t * 0.022;
        return mirar(c.add(Math.cos(ang) * 4.1, 3.4, Math.sin(ang) * 4.1), c.add(0, 0.9, 0));
    }

    private static Vec3d ojos(Entity e, float tickDelta) {
        return e.getLerpedPos(tickDelta).add(0, e.getStandingEyeHeight(), 0);
    }

    private static float suave(float x) {
        x = MathHelper.clamp(x, 0f, 1f);
        return x * x * (3 - 2 * x);
    }

    public static Toma mirar(Vec3d desde, Vec3d hacia) {
        Vec3d d = hacia.subtract(desde);
        float yaw = (float) Math.toDegrees(Math.atan2(d.z, d.x)) - 90f;
        float pitch = (float) -Math.toDegrees(Math.atan2(d.y, Math.sqrt(d.x * d.x + d.z * d.z)));
        return new Toma(desde, yaw, pitch);
    }

    private static final Identifier FINISH = Identifier.of("ruleta", "textures/gui/finish.png");

    /** El letrero viene en el paquete de sonidos; sin el, se escribe con texto. */
    private static void dibujarFinish(DrawContext ctx, int w, int h) {
        var mc = MinecraftClient.getInstance();
        // entra de golpe: grande y se asienta en su tamano
        float golpe = actual.plano().equals("cara") ? 1f + 0.6f * (1f - suave(t() / 5f)) : 1f;
        int ancho = (int) (w * 0.62f * golpe);
        int alto = ancho * 156 / 870;
        int x = (w - ancho) / 2, y = (int) (h * 0.68f) - alto / 2;
        if (mc.getResourceManager().getResource(FINISH).isPresent()) {
            RenderSystem.enableBlend();
            ctx.drawTexture(FINISH, x, y, ancho, alto, 0f, 0f, 870, 156, 870, 156);
            RenderSystem.disableBlend();
        } else {
            ctx.drawCenteredTextWithShadow(mc.textRenderer, "FINISH HIM", w / 2, y, 0xFFCC2222);
        }
    }

    public static void dibujar(DrawContext ctx) {
        var mc = MinecraftClient.getInstance();
        int w = ctx.getScaledWindowWidth(), h = ctx.getScaledWindowHeight();
        int franja = (int) (h * 0.12f * suave(t() / 6f + 0.5f));
        ctx.fill(0, 0, w, franja, 0xFF000000);
        ctx.fill(0, h - franja, w, h, 0xFF000000);
        if (actual.texto().equals("FINISH")) {
            dibujarFinish(ctx, w, h);
            return;
        }
        String[] lineas = actual.texto().split("\n");
        for (int i = 0; i < lineas.length; i++) {
            if (lineas[i].isEmpty()) continue;
            float escala = i == lineas.length - 1 ? 2.2f : 1.2f;
            int y = h - franja - 48 + i * 18;
            ctx.getMatrices().push();
            ctx.getMatrices().translate(w / 2f, y, 0);
            ctx.getMatrices().scale(escala, escala, 1f);
            ctx.drawCenteredTextWithShadow(mc.textRenderer, lineas[i], 0, 0, i == 0 && lineas.length > 1 ? 0xFFCC3333 : 0xFFFFFFFF);
            ctx.getMatrices().pop();
        }
    }
}
