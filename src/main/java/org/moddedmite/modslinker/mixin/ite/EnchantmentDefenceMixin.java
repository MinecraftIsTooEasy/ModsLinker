package org.moddedmite.modslinker.mixin.ite;

import net.minecraft.Enchantment;
import net.minecraft.EnumRarity;
import net.minecraft.Item;
import net.minecraft.ItemTool;
import net.xiaoyu233.mitemod.miteite.item.enchantment.EnchantmentDefence;
import net.xiaoyu233.mitemod.miteite.registry.ITERegistryImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantmentDefence.class)
public abstract class EnchantmentDefenceMixin extends Enchantment {

	protected EnchantmentDefenceMixin(int id, EnumRarity rarity, int difficulty) {
		super(id, rarity, difficulty);
	}

	@ModifyArg(method = "<init>",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/Enchantment;<init>(ILnet/minecraft/EnumRarity;I)V"),
			index = 1)
	private static EnumRarity defenceRarity(EnumRarity rarity) {
		return EnumRarity.uncommon;
	}

	@ModifyArg(method = "<init>",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/Enchantment;<init>(ILnet/minecraft/EnumRarity;I)V"),
			index = 2)
	private static int defenceDifficulty(int difficulty) {
		return 15;
	}

	@Inject(method = "canEnchantItem", at = @At("HEAD"), cancellable = true)
	private void defenceAllWeapons(Item item, CallbackInfoReturnable<Boolean> cir) {
		if (ITERegistryImpl.weaponCriteria.stream().anyMatch(x -> x.test(item))) {
			cir.setReturnValue(true);
		}
	}
}
