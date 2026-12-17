package org.moddedmite.modslinker.mixin.itfr;

import net.minecraft.EntityZombie;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.RandomItemListEntry;
import net.minecraft.WeightedRandom;
import net.minecraft.World;
import net.oilcake.mitelros.entity.mob.EntityRetinueZombie;
import net.xiaoyu233.mitemod.miteite.item.MITEITEItemRegistryInit;
import net.xiaoyu233.mitemod.miteite.util.Constant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(EntityRetinueZombie.class)
public abstract class EntityRetinueZombieMixin extends EntityZombie {
	@Unique
	private static final int GROWTH_ACCELERATION = 2;
	@Unique
	private static final int ITE_START_DAY = 32;
	@Unique
	private static final int ITE_STAGE_DAYS = 32;

	@Unique
	private static final Item[][] EARLY_ARMOR = {
			{Item.helmetLeather, Item.helmetChainRustedIron, Item.helmetRustedIron},
			{Item.plateLeather, Item.plateChainRustedIron, Item.plateRustedIron},
			{Item.legsLeather, Item.legsChainRustedIron, Item.legsRustedIron},
			{Item.bootsLeather, Item.bootsChainRustedIron, Item.bootsRustedIron}
	};

	@Unique
	private static final int[] ITE_ARMOR_TIER = {2, 5, 7, 9, 10, 11};
	@Unique
	private static final Item[][] ITE_WEAPONS = {
			{Item.swordCopper, Item.pickaxeCopper, Item.warHammerCopper},
			{Item.swordIron, Item.pickaxeIron, Item.warHammerIron},
			{Item.swordAncientMetal, Item.pickaxeAncientMetal, Item.warHammerAncientMetal},
			{Item.swordMithril, Item.pickaxeMithril, Item.warHammerMithril},
			{Item.swordAdamantium, Item.pickaxeAdamantium, Item.warHammerAdamantium},
			{MITEITEItemRegistryInit.VIBRANIUM_SWORD, MITEITEItemRegistryInit.VIBRANIUM_PICKAXE, MITEITEItemRegistryInit.VIBRANIUM_WAR_HAMMER}
	};
	@Unique
	private static final int[] ITE_WEAPON_WEIGHTS = {2, 1, 1};

	protected EntityRetinueZombieMixin(World world) {
		super(world);
	}

	@Inject(method = "addRandomWeapon", at = @At("HEAD"), cancellable = true)
	private void retinueWeapon(CallbackInfo ci) {
		int day = this.worldObj.getDayOfWorld();
		List<RandomItemListEntry> items = new ArrayList<>();
		if (day >= ITE_START_DAY) {
			int stage = iteStage(day);
			Item[] weapons = ITE_WEAPONS[stage];
			for (int i = 0; i < weapons.length; ++i) {
				addEntry(items, weapons[i], ITE_WEAPON_WEIGHTS[i]);
			}
		} else {
			int grownDay = day * GROWTH_ACCELERATION;
			if (grownDay < 24) {
				addEntry(items, Item.clubWood, 2);
				addEntry(items, Item.daggerRustedIron, 1);
			}
			if (grownDay >= 24) {
				addEntry(items, Item.swordRustedIron, 1);
			}
			if (grownDay >= 12) {
				addEntry(items, Item.pickaxeRustedIron, 1);
			}
			if (grownDay >= 24) {
				addEntry(items, Item.warHammerRustedIron, 1);
			}
		}
		RandomItemListEntry entry = (RandomItemListEntry) WeightedRandom.getRandomItem(this.getRNG(), items);
		this.setHeldItemStack(new ItemStack(entry.item).randomizeForMob(this, true));
		ci.cancel();
	}

	@Inject(method = "addRandomEquipment", at = @At("HEAD"), cancellable = true)
	private void retinueEquipment(CallbackInfo ci) {
		int day = this.worldObj.getDayOfWorld();
		if (day >= ITE_START_DAY) {
			int armorTier = ITE_ARMOR_TIER[iteStage(day)];
			for (int slot = 0; slot < 4; ++slot) {
				Item item = Constant.ARMORS[slot][armorTier];
				this.setCurrentItemOrArmor(4 - slot, new ItemStack(item).randomizeForMob(this, true));
			}
		} else {
			int grownDay = day * GROWTH_ACCELERATION;
			for (int slot = 0; slot < 4; ++slot) {
				Item item = pickEarlyArmor(grownDay, slot);
				this.setCurrentItemOrArmor(4 - slot, new ItemStack(item).randomizeForMob(this, true));
			}
		}
		this.addRandomWeapon();
		ci.cancel();
	}

	@Unique
	private static int iteStage(int day) {
		return Math.min((day - ITE_START_DAY) / ITE_STAGE_DAYS, ITE_ARMOR_TIER.length - 1);
	}

	@Unique
	private Item pickEarlyArmor(int grownDay, int slot) {
		Item[] pieces = EARLY_ARMOR[slot];
		List<RandomItemListEntry> entries = new ArrayList<>();
		if (grownDay <= 31) {
			addEntry(entries, pieces[0], 6);
		}
		if (grownDay >= 12) {
			addEntry(entries, pieces[1], 3);
		}
		if (grownDay >= 24) {
			addEntry(entries, pieces[2], 1);
		}
		return ((RandomItemListEntry) WeightedRandom.getRandomItem(this.getRNG(), entries)).item;
	}

	@Unique
	private static void addEntry(List<RandomItemListEntry> list, Item item, int weight) {
		list.add(new RandomItemListEntry(item, weight));
	}
}
