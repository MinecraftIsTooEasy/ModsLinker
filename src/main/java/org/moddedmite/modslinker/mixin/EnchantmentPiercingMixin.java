package org.moddedmite.modslinker.mixin;

import net.minecraft.Enchantment;
import net.minecraft.EnchantmentPiercing;
import net.minecraft.EnumRarity;
import net.xiaoyu233.mitemod.miteite.api.ITEEnchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.SoftOverride;

@Mixin(EnchantmentPiercing.class)
public abstract class EnchantmentPiercingMixin extends Enchantment implements ITEEnchantment {

	protected EnchantmentPiercingMixin(int id, EnumRarity rarity, int difficulty) {
		super(id, rarity, difficulty);
	}

	@SoftOverride
	public int getNumLevelsForVibranium() {
		return 7;
	}
}
