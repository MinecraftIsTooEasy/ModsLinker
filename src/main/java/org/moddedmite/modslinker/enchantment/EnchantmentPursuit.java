package org.moddedmite.modslinker.enchantment;

import net.minecraft.CreativeTabs;
import net.minecraft.Enchantment;
import net.minecraft.EnumRarity;
import net.minecraft.Item;
import net.minecraft.ItemSword;

public class EnchantmentPursuit extends Enchantment {
	protected EnchantmentPursuit(int id, EnumRarity rarity, int difficulty) {
		super(id, rarity, difficulty);
	}

	@Override
	public int getNumLevels() {
		return 5;
	}

	@Override
	public String getNameSuffix() {
		return "pursuit";
	}

	@Override
	public boolean canApplyTogether(Enchantment other) {
		return super.canApplyTogether(other) && other != vampiric;
	}

	@Override
	public boolean canEnchantItem(Item item) {
		return item instanceof ItemSword;
	}

	@Override
	public boolean isOnCreativeTab(CreativeTabs creativeModeTab) {
		return creativeModeTab == CreativeTabs.tabCombat;
	}
}
