package band.kessokuteatime.taptab.mixin;

import band.kessokuteatime.taptab.TapTab;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public abstract class KeyboardHandlerMixin {
	@Inject(method = "keyPress", at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/KeyMapping;click(Lcom/mojang/blaze3d/platform/InputConstants$Key;)V"
	))
	private void taptab$recordKeyRepeat(long window, int action, KeyEvent event, CallbackInfo ci) {
		TapTab.recordKeyRepeat(action, event);
	}
}
