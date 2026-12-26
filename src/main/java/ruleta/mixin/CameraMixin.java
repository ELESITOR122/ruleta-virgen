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
    @Shadow protected abstract void setPos(double x, double y, double z);
    @Shadow public abstract net.minecraft.util.math.Vec3d getPos();
    @Shadow private boolean thirdPerson;

    @Inject(method = "update", at = @At("TAIL"))
    private void ruleta$sacudir(BlockView area, Entity focus, boolean thirdPerson, boolean inverse, float tickDelta, CallbackInfo ci) {
        if (ruleta.client.CineCliente.activa()) {
            var toma = ruleta.client.CineCliente.toma(tickDelta);
            this.thirdPerson = true;
            setPos(toma.pos().x, toma.pos().y, toma.pos().z);
            setRotation(toma.yaw() + Anim.sacudidaYaw(), toma.pitch() + Anim.sacudidaPitch());
            return;
        }
        float yaw = getYaw(), pitch = getPitch();
        float fuerza = Anim.miraFuerza();
        var mc = net.minecraft.client.MinecraftClient.getInstance();
        if (fuerza > 0f && mc.world != null) {
            var otro = mc.world.getEntityById(Anim.miraId());
            if (otro != null && otro != focus) {
                var t = ruleta.client.CineCliente.mirar(getPos(), otro.getLerpedPos(tickDelta).add(0, otro.getStandingEyeHeight(), 0));
                yaw += net.minecraft.util.math.MathHelper.wrapDegrees(t.yaw() - yaw) * fuerza;
                pitch += (t.pitch() - pitch) * fuerza;
            }
        }
        setRotation(yaw + Anim.sacudidaYaw(), pitch + Anim.sacudidaPitch());
    }
}
