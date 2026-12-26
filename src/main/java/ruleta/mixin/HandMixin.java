package ruleta.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ruleta.client.Anim;
import ruleta.client.Dedos;
import ruleta.client.Items;

/** Primera persona: brazos con tu skin mientras usas la pistola, objetos y gestos. */
@Mixin(HeldItemRenderer.class)
public abstract class HandMixin {
    @Inject(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
            at = @At("HEAD"), cancellable = true)
    private void ruleta$manos(float tickDelta, MatrixStack m, VertexConsumerProvider.Immediate v, ClientPlayerEntity player, int light, CallbackInfo ci) {
        if (ruleta.client.CineCliente.activa()) { ci.cancel(); return; }
        Anim.Estado e = Anim.de(player.getId());
        if (e == null || e.tipo().equals("enojado")) {
            var enMano = player.getMainHandStack();
            if (!ruleta.Objetos.esDelJuego(enMano)) return;
            // sostener: tu brazo con tu skin y el objeto, respirando un poco
            ci.cancel();
            float aire = (float) Math.sin(System.currentTimeMillis() / 450.0) * 0.012f;
            boolean pistola = enMano.get(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA) != null
                && enMano.get(net.minecraft.component.DataComponentTypes.CUSTOM_MODEL_DATA).value() == 7101;
            ruleta$brazo(r(player), m, v, light, player, 1, -0.12f, 0.06f + aire, 0f, null);
            if (pistola) ruleta$brazo(r(player), m, v, light, player, -1, -0.1f, -0.12f + aire, 0f, null);
            m.push();
            m.translate(pistola ? 0.4f : 0.48f, -0.42f + aire, -0.72f);
            ((HeldItemRenderer) (Object) this).renderItem(player, enMano, ModelTransformationMode.FIRST_PERSON_RIGHT_HAND, false, m, v, light);
            m.pop();
            v.draw();
            return;
        }
        ci.cancel();
        float s = e.suave();
        float t = e.t();
        String tipo = e.tipo();
        PlayerEntityRenderer r = r(player);

        if (tipo.startsWith("aim")) {
            boolean yo = tipo.equals("aimself");
            float golpe = t > 16 && t < 22 ? (22 - t) / 6f : 0f;
            float temblor = (float) Math.sin(t * 2.7) * 0.006f;
            ruleta$brazo(r, m, v, light, player, 1, -0.25f * s + temblor, -0.45f * (1 - s) + 0.12f * s + golpe * 0.08f, golpe * 0.15f, null);
            ruleta$brazo(r, m, v, light, player, -1, -0.28f * s, -0.6f * (1 - s) + 0.02f * s, golpe * 0.12f, null);
            ruleta$objeto(m, v, light, player, 7101, 0.56f - 0.46f * s, -0.52f - 0.4f * (1 - s) + 0.18f * s, -0.72f + golpe * 0.2f, yo ? 180f * s : 0f, golpe * 25f);
        } else if (tipo.startsWith("use_")) {
            int numero = Integer.parseInt(tipo.substring(4));
            float giro = numero == 7103 ? 65f * s : (float) Math.sin(t / 3f) * 12f;
            float x = 0.56f - 0.4f * s, y = -0.7f + 0.35f * s;
            ruleta$brazo(r, m, v, light, player, 1, -0.3f * s, -0.4f * (1 - s) + 0.12f * s, 0f, null);
            ruleta$brazo(r, m, v, light, player, -1, -0.15f * s, -0.7f * (1 - s), 0f, null);
            ruleta$objeto(m, v, light, player, numero, x, y, -0.72f, 0f, giro);
        } else {
            String gesto = tipo.substring(6);
            float onda = (float) Math.sin(t / 2.5f);
            float dx = gesto.equals("saludo") ? onda * 0.15f : 0f;
            float dz = gesto.equals("puno") ? -Math.abs(onda) * 0.25f : 0f;
            float junta = gesto.equals("aplauso") ? Math.abs(onda) * 0.2f : 0f;
            ruleta$brazo(r, m, v, light, player, 1, -0.22f * s + dx - junta, -0.6f * (1 - s) + 0.22f * s, dz, gesto);
            if (gesto.equals("aplauso")) ruleta$brazo(r, m, v, light, player, -1, -0.22f * s - junta, -0.6f * (1 - s) + 0.22f * s, 0f, gesto);
        }
        v.draw();
    }

    private static PlayerEntityRenderer r(ClientPlayerEntity player) {
        return (PlayerEntityRenderer) MinecraftClient.getInstance().getEntityRenderDispatcher().<ClientPlayerEntity>getRenderer(player);
    }

    /** Mismas transformaciones que el brazo vacio de Minecraft, mas un desplazamiento. */
    private void ruleta$brazo(PlayerEntityRenderer r, MatrixStack m, VertexConsumerProvider v, int light, ClientPlayerEntity p,
                              int lado, float dx, float dy, float dz, String gesto) {
        m.push();
        m.translate(lado * (0.64f + dx), -0.6f + dy, -0.72f + dz);
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(lado * 45f));
        m.translate(lado * -1f, 3.6f, 3.5f);
        m.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(lado * 120f));
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(200f));
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(lado * -135f));
        m.translate(lado * 5.6f, 0f, 0f);
        if (lado > 0) r.renderRightArm(m, v, light, p);
        else r.renderLeftArm(m, v, light, p);
        if (gesto != null) {
            var dedos = Dedos.de(gesto);
            dedos.copyTransform(lado > 0 ? r.getModel().rightArm : r.getModel().leftArm);
            dedos.render(m, v.getBuffer(RenderLayer.getEntityTranslucent(p.getSkinTextures().texture())), light, OverlayTexture.DEFAULT_UV);
        }
        m.pop();
    }

    private void ruleta$objeto(MatrixStack m, VertexConsumerProvider v, int light, ClientPlayerEntity p,
                               int numero, float x, float y, float z, float yaw, float pitch) {
        m.push();
        m.translate(x, y, z);
        m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
        m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
        ((HeldItemRenderer) (Object) this).renderItem(p, Items.modelo(numero), ModelTransformationMode.FIRST_PERSON_RIGHT_HAND, false, m, v, light);
        m.pop();
    }
}
