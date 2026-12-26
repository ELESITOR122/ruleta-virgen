package ruleta.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.EntityType;
import org.lwjgl.glfw.GLFW;
import ruleta.FxPayload;

public class RuletaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBinding rueda = KeyBindingHelper.registerKeyBinding(new KeyBinding("Rueda de gestos", GLFW.GLFW_KEY_G, "Ruleta Virgen"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (rueda.wasPressed()) {
                if (client.player != null && client.currentScreen == null) client.setScreen(new RuedaScreen());
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(FxPayload.ID, (payload, context) ->
            Anim.recibir(payload.entidad(), payload.tipo(), context.player().getId() == payload.entidad()));
        ClientPlayNetworking.registerGlobalReceiver(ruleta.CinePayload.ID, (payload, context) -> CineCliente.recibir(payload));
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, ctx) -> {
            if (type == EntityType.PLAYER && renderer instanceof PlayerEntityRenderer player) {
                helper.register(new ExtraFeature(player));
            }
        });
    }
}
