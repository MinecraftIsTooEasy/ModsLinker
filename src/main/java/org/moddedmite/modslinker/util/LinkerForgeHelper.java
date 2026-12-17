package org.moddedmite.modslinker.util;

import net.minecraft.EnchantmentHelper;
import net.minecraft.ItemStack;
import net.moddedmite.mitemod.bex.register.BEXEnchantments;

public final class LinkerForgeHelper {
	private LinkerForgeHelper() {
	}

	public static int forgeLevel(ItemStack stack) {
		return stack == null ? 0 : EnchantmentHelper.getEnchantmentLevel(BEXEnchantments.EnchantmentForge, stack);
	}

	public static int applyForgeTime(int original, ItemStack axe, ItemStack hammer) {
		int level = forgeLevel(axe) + forgeLevel(hammer);
		if (level <= 0) {
			return original;
		}
		float factor = Math.max(0.0F, 1.0F - 0.1F * level);
		return Math.max(10, Math.round(original * factor));
	}

	public static int restoreFailureChance(ItemStack axe, ItemStack hammer) {
		return (forgeLevel(axe) + forgeLevel(hammer)) * 2;
	}
}
