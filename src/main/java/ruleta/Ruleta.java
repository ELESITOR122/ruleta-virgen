package ruleta;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.*;

public class Ruleta implements ModInitializer {
    public static final List<String> GESTOS = List.of("arriba", "abajo", "medio", "paz", "saludo", "senalar", "puno", "ok", "rock", "aplauso");
    private final Map<UUID, Long> espera = new HashMap<>();

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(FxPayload.ID, FxPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(CinePayload.ID, CinePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(GestoPayload.ID, GestoPayload.CODEC);

        net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.END_SERVER_TICK.register(server -> Cine.tick());
        CommandRegistrationCallback.EVENT.register((dispatcher, access, env) -> dispatcher.register(
            CommandManager.literal("rvcine").requires(s -> s.hasPermissionLevel(2))
                .then(CommandManager.argument("escena", StringArgumentType.word()).executes(ctx -> {
                    Cine.orden(ctx.getSource(), StringArgumentType.getString(ctx, "escena"));
                    return 1;
                }))));
        CommandRegistrationCallback.EVENT.register((dispatcher, access, env) -> dispatcher.register(
            CommandManager.literal("rvfx").requires(s -> s.hasPermissionLevel(2))
                .then(CommandManager.argument("quien", EntityArgumentType.entities())
                    .then(CommandManager.argument("tipo", StringArgumentType.word()).executes(ctx -> {
                        String tipo = StringArgumentType.getString(ctx, "tipo");
                        for (Entity e : EntityArgumentType.getEntities(ctx, "quien")) {
                            if (!(e instanceof ServerPlayerEntity)) continue;
                            for (ServerPlayerEntity p : ctx.getSource().getServer().getPlayerManager().getPlayerList()) {
                                ServerPlayNetworking.send(p, new FxPayload(e.getId(), tipo));
                            }
                        }
                        return 1;
                    })))));

        ServerPlayNetworking.registerGlobalReceiver(GestoPayload.ID, (payload, context) -> {
            ServerPlayerEntity player = context.player();
            if (!GESTOS.contains(payload.gesto()) || player.isSpectator()) return;
            long ahora = player.getServerWorld().getTime();
            if (ahora - espera.getOrDefault(player.getUuid(), -100L) < 30) return;
            espera.put(player.getUuid(), ahora);
            player.server.getCommandManager().executeWithPrefix(
                player.getCommandSource().withLevel(2).withSilent(), "function ruleta:gesto/" + payload.gesto());
        });
    }
}
