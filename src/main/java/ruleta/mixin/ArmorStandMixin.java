package ruleta.mixin;

import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ruleta.Objetos;

/** Los bots son soportes de armadura: sin esto se tragan el clic y la pistola no dispara. */
@Mixin(ArmorStandEntity.class)
public class ArmorStandMixin {
    @Inject(method = "interactAt", at = @At("HEAD"), cancellable = true)
    private void ruleta$dejarPasar(PlayerEntity player, Vec3d hitPos, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        if (Objetos.esDelJuego(player.getStackInHand(hand))) cir.setReturnValue(ActionResult.PASS);
    }
}
