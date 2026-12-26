package ruleta.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ruleta.client.Anim;

@Mixin(GameRenderer.class)
public class FovMixin {
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"))
    private void ruleta$inclinar(net.minecraft.client.util.math.MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        float roll = Anim.roll();
        if (roll != 0f) matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(roll));
    }

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void ruleta$fov(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Double> cir) {
        if (changingFov) cir.setReturnValue(cir.getReturnValue() * Anim.fov());
    }
}
