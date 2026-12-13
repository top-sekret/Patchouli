package vazkii.patchouli.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import vazkii.patchouli.client.base.ClientTicker;

@Mixin(GameRenderer.class)
public class MixinGameRenderer {
	// 26.3: GameRenderer.render() is argument-less; the DeltaTracker moved to Minecraft
	@Inject(at = @At("HEAD"), method = "render()V")
	public void patchouli_renderStart(CallbackInfo info) {
		ClientTicker.renderTickStart(Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false));
	}

	@Inject(at = @At("RETURN"), method = "render()V")
	public void patchouli_renderEnd(CallbackInfo info) {
		ClientTicker.renderTickEnd();
	}

}