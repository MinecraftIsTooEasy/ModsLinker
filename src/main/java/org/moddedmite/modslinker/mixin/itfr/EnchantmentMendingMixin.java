package org.moddedmite.modslinker.mixin.itfr;

import net.minecraft.Item;
import net.minecraft.ItemFishingRod;
import net.oilcake.mitelros.enchantment.EnchantmentMending;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentMending.class)
public class EnchantmentMendingMixin {

	@Inject(method = "canEnchantItem", at = @At("HEAD"), cancellable = true)
	private void allowFishingRod(Item item, CallbackInfoReturnable<Boolean> cir) {
		if (item instanceof ItemFishingRod) {
			cir.setReturnValue(true);
		}
	}
}
