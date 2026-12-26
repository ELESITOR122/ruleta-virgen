package ruleta.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ruleta.client.Anim;

/** Tu personaje hace el gesto: los demas lo ven con tu skin. */
@Mixin(PlayerEntityModel.class)
public class PoseMixin<T extends LivingEntity> {
    @Shadow @Final public ModelPart leftSleeve;
    @Shadow @Final public ModelPart rightSleeve;

    @Inject(method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    @SuppressWarnings("unchecked")
    private void ruleta$pose(T entity, float a, float b, float c, float headYaw, float headPitch, CallbackInfo ci) {
        Anim.Estado e = Anim.de(entity.getId());
        if (e == null) return;
        PlayerEntityModel<T> model = (PlayerEntityModel<T>) (Object) this;
        float s = e.suave();
        float onda = (float) Math.sin(e.t() / 2.5f);
        ModelPart d = model.rightArm, i = model.leftArm;
        switch (e.tipo()) {
            case "enojado" -> {
                ruleta$mover(d, -0.95f, -0.75f, 0, s); ruleta$mover(i, -0.95f, 0.75f, 0, s);
                model.head.pitch = 0.22f;
                model.head.yaw += (float) Math.sin(e.t() / 17f + entity.getId()) * 0.55f;
                model.hat.copyTransform(model.head);
            }
            case "aimlong" -> { ruleta$mover(d, -1.57f + model.head.pitch, model.head.yaw, 0, s); ruleta$mover(i, -1.35f, 0.5f, 0, s); }
            case "aim" -> { ruleta$mover(d, -1.57f + model.head.pitch, model.head.yaw, 0, s); ruleta$mover(i, -1.35f, 0.5f, 0, s); }
            case "aimself" -> { ruleta$mover(d, -1.9f, -0.75f, 0, s); ruleta$mover(i, -1.2f, 0.6f, 0, s); }
            case "emote_arriba", "emote_abajo", "emote_senalar" -> ruleta$mover(d, -1.57f, model.head.yaw, 0, s);
            case "emote_medio", "emote_paz", "emote_rock", "emote_ok" -> ruleta$mover(d, -2.3f, -0.15f, 0, s);
            case "emote_saludo" -> ruleta$mover(d, -2.8f, 0, onda * 0.5f, s);
            case "emote_puno" -> ruleta$mover(d, -1.57f + Math.abs(onda) * 0.35f, 0, 0, s);
            case "emote_aplauso" -> { ruleta$mover(d, -1.4f, -0.25f - Math.abs(onda) * 0.45f, 0, s); ruleta$mover(i, -1.4f, 0.25f + Math.abs(onda) * 0.45f, 0, s); }
            default -> { if (e.tipo().startsWith("use_")) { ruleta$mover(d, -1.5f, -0.35f, 0, s); ruleta$mover(i, -0.9f, 0.4f, 0, s); } }
        }
        rightSleeve.copyTransform(d);
        leftSleeve.copyTransform(i);
    }

    private static void ruleta$mover(ModelPart p, float pitch, float yaw, float roll, float s) {
        p.pitch += (pitch - p.pitch) * s;
        p.yaw += (yaw - p.yaw) * s;
        p.roll += (roll - p.roll) * s;
    }
}
