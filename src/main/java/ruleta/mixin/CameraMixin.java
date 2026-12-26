package ruleta.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ruleta.client.Anim;

@Mixin(Camera.class)
public abstract class CameraMixin {
    @Shadow protected abstract void setRotation(float yaw, float pitch);
    @Shadow public abstract float getYaw();
    @Shadow public abstract float getPitch();

    @Inject(method = "update", at = @At("TAIL"))
    private void ruleta$sacudir(BlockView area, Entity focus, boolean thirdPerson, boolean inverse, float tickDelta, CallbackInfo ci) {
        float y = Anim.sacudidaYaw(), p = Anim.sacudidaPitch();
        if (y != 0f || p != 0f) setRotation(getYaw() + y, getPitch() + p);
    }
}
