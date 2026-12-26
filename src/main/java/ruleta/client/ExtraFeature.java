package ruleta.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** Dedos y pistola en la mano, vistos en tercera persona. */
public class ExtraFeature extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {
    public ExtraFeature(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> ctx) {
        super(ctx);
    }

    @Override
    public void render(MatrixStack m, VertexConsumerProvider v, int light, AbstractClientPlayerEntity p,
                       float limbAngle, float limbDistance, float tickDelta, float progress, float headYaw, float headPitch) {
        Anim.Estado e = Anim.de(p.getId());
        if (e == null) return;
        if (e.tipo().startsWith("emote_")) {
            var dedos = Dedos.de(e.tipo().substring(6));
            var capa = v.getBuffer(RenderLayer.getEntityTranslucent(p.getSkinTextures().texture()));
            dedos.copyTransform(getContextModel().rightArm);
            dedos.render(m, capa, light, OverlayTexture.DEFAULT_UV);
            if (e.tipo().equals("emote_aplauso")) {
                m.push();
                dedos.copyTransform(getContextModel().leftArm);
                dedos.render(m, capa, light, OverlayTexture.DEFAULT_UV);
                m.pop();
            }
        } else if (e.tipo().startsWith("aim")) {
            m.push();
            getContextModel().rightArm.rotate(m);
            m.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90f));
            m.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(e.tipo().equals("aimself") ? 0f : 180f));
            m.translate(1 / 16f, 0.125f, -0.625f);
            MinecraftClient.getInstance().getItemRenderer().renderItem(p, Items.modelo(7101),
                ModelTransformationMode.THIRD_PERSON_RIGHT_HAND, false, m, v, p.getWorld(), light, OverlayTexture.DEFAULT_UV, p.getId());
            m.pop();
        }
    }
}
