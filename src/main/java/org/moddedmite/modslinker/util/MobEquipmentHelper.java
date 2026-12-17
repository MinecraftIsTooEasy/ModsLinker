package org.moddedmite.modslinker.util;

import java.util.List;
import java.util.Random;

import net.minecraft.Enchantment;
import net.minecraft.EnchantmentData;
import net.minecraft.EnchantmentHelper;
import net.minecraft.EntityLiving;
import net.minecraft.ItemArmor;
import net.minecraft.ItemStack;
import net.minecraft.NBTTagCompound;
import net.xiaoyu233.mitemod.miteite.item.ArmorModifierTypes;
import net.xiaoyu233.mitemod.miteite.item.ModifierUtils;
import net.xiaoyu233.mitemod.miteite.item.ToolModifierTypes;

public final class MobEquipmentHelper {
    private static final float ENCHANT_CHANCE = 0.5F;
    private static final int ENCHANT_START_DAY = 32;
    private static final int MIN_ENCHANT_LEVELS = 40;
    private static final int MIN_ENCHANT_XP = Enchantment.getExperienceCost(MIN_ENCHANT_LEVELS);
    private static final int MAX_ENCHANT_ATTEMPTS = 64;
    private static final int REQUIRED_MODIFIER_LEVELS = 4;

    private MobEquipmentHelper() {
    }

    public static void buff(ItemStack stack, EntityLiving owner) {
        Random rand = owner.getRNG();
        if (owner.worldObj != null && owner.worldObj.getDayOfWorld() >= ENCHANT_START_DAY && rand.nextFloat() < ENCHANT_CHANCE) {
            enchant(rand, stack);
        }
        applyModifiers(stack, rand);
    }

    private static void enchant(Random rand, ItemStack stack) {
        if (stack.getItem().getItemEnchantability() <= 0) {
            return;
        }
        int levels = MIN_ENCHANT_LEVELS + rand.nextInt(21);
        List<EnchantmentData> result = null;
        for (int attempt = 0; attempt < MAX_ENCHANT_ATTEMPTS; ++attempt) {
            List<EnchantmentData> candidate = EnchantmentHelper.buildEnchantmentList(rand, stack, levels);
            if (candidate == null) {
                return;
            }
            result = candidate;
            if (enchantmentXp(candidate) >= MIN_ENCHANT_XP) {
                break;
            }
            levels += 10;
        }
        if (result == null) {
            return;
        }
        for (EnchantmentData data : result) {
            stack.addEnchantment(data.enchantmentobj, data.enchantmentLevel);
        }
    }

    private static int enchantmentXp(List<EnchantmentData> enchantments) {
        int levels = 0;
        for (EnchantmentData data : enchantments) {
            Enchantment enchantment = data.enchantmentobj;
            levels += enchantment.hasLevels()
                    ? enchantment.getMinEnchantmentLevelsCost(data.enchantmentLevel)
                    : enchantment.getMinEnchantmentLevelsCost();
        }
        return Enchantment.getExperienceCost(levels);
    }

    private static void applyModifiers(ItemStack stack, Random rand) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            stack.setTagCompound(tag = new NBTTagCompound());
        }
        NBTTagCompound modifiers;
        if (tag.hasKey("modifiers")) {
            modifiers = tag.getCompoundTag("modifiers");
        } else {
            modifiers = new NBTTagCompound();
            tag.setCompoundTag("modifiers", modifiers);
        }
        boolean isArmor = stack.getItem() instanceof ItemArmor;
        int total = isArmor ? armorModifierLevels(tag) : toolModifierLevels(tag);
        while (total < REQUIRED_MODIFIER_LEVELS) {
            String nbtName;
            if (isArmor) {
                ArmorModifierTypes pick = ModifierUtils.getModifierWithWeight(
                        ModifierUtils.getAllCanBeAppliedArmorModifiers(stack), rand);
                if (pick == null) break;
                nbtName = pick.nbtName;
            } else {
                ToolModifierTypes pick = ModifierUtils.getModifierWithWeight(
                        ModifierUtils.getAllCanBeAppliedToolModifiers(stack), rand);
                if (pick == null) break;
                nbtName = pick.nbtName;
            }
            modifiers.setInteger(nbtName, modifiers.getInteger(nbtName) + 1);
            ++total;
        }
    }

    private static int armorModifierLevels(NBTTagCompound tag) {
        int total = 0;
        for (ArmorModifierTypes type : ArmorModifierTypes.values()) {
            total += type.getModifierLevel(tag);
        }
        return total;
    }

    private static int toolModifierLevels(NBTTagCompound tag) {
        int total = 0;
        for (ToolModifierTypes type : ToolModifierTypes.values()) {
            total += type.getModifierLevel(tag);
        }
        return total;
    }
}
