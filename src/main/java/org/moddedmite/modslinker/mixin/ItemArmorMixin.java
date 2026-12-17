package org.moddedmite.modslinker.mixin;

import net.minecraft.EntityLivingBase;
import net.minecraft.ItemArmor;
import net.minecraft.ItemStack;
import net.oilcake.mitelros.config.ITFConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemArmor.class)
public class ItemArmorMixin {
	@Redirect(method = "getProtectionAfterDamageFactor",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/ItemArmor;getDamageFactor(Lnet/minecraft/ItemStack;Lnet/minecraft/EntityLivingBase;)F"))
	private float instinctArmorRatio(ItemArmor armor, ItemStack itemStack, EntityLivingBase owner) {
		if (owner != null && !owner.isEntityPlayer() && ITFConfig.TagInstinctSurvival.getBooleanValue()) {
			return 2.0F;
		}
		return armor.getDamageFactor(itemStack, owner);
	}
}
