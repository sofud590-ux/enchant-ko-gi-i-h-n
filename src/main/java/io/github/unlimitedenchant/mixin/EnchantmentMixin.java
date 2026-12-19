package io.github.unlimitedenchant.mixin;

import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {

	@Inject(method = "getMaxLevel", at = @At("HEAD"), cancellable = true)
	private void unlimitedenchant$maxLevel(CallbackInfoReturnable<Integer> cir) {
		cir.setReturnValue(255);
	}
}
