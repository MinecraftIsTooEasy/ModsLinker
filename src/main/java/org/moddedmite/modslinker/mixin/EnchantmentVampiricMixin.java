package org.moddedmite.modslinker.mixin;

import net.minecraft.Enchantment;
import net.minecraft.EnchantmentVampiric;
import net.minecraft.EnumRarity;
import org.moddedmite.modslinker.enchantment.LinkerEnchantments;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(EnchantmentVampiric.class)
public abstract class EnchantmentVampiricMixin extends Enchantment {

	protected EnchantmentVampiricMixin(int id, EnumRarity rarity, int difficulty) {
		super(id, rarity, difficulty);
	}

	@Override
	public boolean canApplyTogether(Enchantment other) {
		return super.canApplyTogether(other) && other != LinkerEnchantments.enchantmentPursuit;
	}
}
