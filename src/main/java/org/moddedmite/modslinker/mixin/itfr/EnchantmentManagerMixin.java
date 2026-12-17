package org.moddedmite.modslinker.mixin.itfr;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.Enchantment;
import net.minecraft.EnchantmentHelper;
import net.minecraft.EntityLivingBase;
import net.minecraft.Item;
import net.minecraft.ItemArmor;
import net.minecraft.ItemStack;
import net.minecraft.Material;
import net.oilcake.mitelros.status.EnchantmentManager;
import org.moddedmite.modslinker.util.EquipmentDropHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnchantmentManager.class)
public class EnchantmentManagerMixin {

	@WrapOperation(method = "thresh",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/EnchantmentHelper;getEnchantmentLevelFraction(Lnet/minecraft/Enchantment;Lnet/minecraft/ItemStack;)F"))
	private float thresherChance(Enchantment enchantment, ItemStack stack, Operation<Float> original,
									   @Local(argsOnly = true) EntityLivingBase target) {
		if (EquipmentDropHelper.isThresherImmune(target)) {
			return 0.0F;
		}
		return Math.min(EnchantmentHelper.getEnchantmentLevel(enchantment, stack) * 0.02F, 1.0F);
	}

	@WrapOperation(method = "thresh",
			at = @At(value = "INVOKE", target = "Lnet/oilcake/mitelros/status/EnchantmentManager;shouldThresh(Lnet/minecraft/ItemStack;)Z"))
	private boolean allowAnyArmor(EnchantmentManager instance, ItemStack itemStack, Operation<Boolean> original) {
		return itemStack.getItem() instanceof ItemArmor || original.call(instance, itemStack);
	}

	@WrapOperation(method = "mendingUpdate",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/Item;getHardestMetalMaterial()Lnet/minecraft/Material;"))
	private Material safeMaterial(Item item, Operation<Material> original) {
		Material material = original.call(item);
		return material != null ? material : Material.wood;
	}
}
