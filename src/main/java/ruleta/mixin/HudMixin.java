package ruleta.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ruleta.client.CineCliente;

@Mixin(InGameHud.class)
public class HudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void ruleta$destello(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        ruleta.client.Destello.dibujar(context);
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void ruleta$cine(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (CineCliente.activa()) {
            CineCliente.dibujar(context);
            ruleta.client.Destello.dibujar(context);
            ci.cancel();
        }
    }
}
