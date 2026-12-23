package com.example.nohurtcam.mixin;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    /**
     * Полностью отменяет тряску камеры при получении урона.
     * Метод tiltViewWhenHurt в Yarn 1.21.4 имеет сигнатуру (MatrixStack, float)V.
     */
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void noHurtCam(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        ci.cancel();
    }
}
