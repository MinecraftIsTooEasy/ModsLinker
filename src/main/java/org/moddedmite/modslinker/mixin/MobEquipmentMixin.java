package org.moddedmite.modslinker.mixin;

import net.minecraft.Enchantment;
import net.minecraft.EnchantmentHelper;
import net.minecraft.EntityLiving;
import net.minecraft.EntityLivingBase;
import net.minecraft.EnumQuality;
import net.minecraft.IMob;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.World;
import net.xiaoyu233.fml.util.ReflectHelper;
import org.moddedmite.modslinker.LinkerConfigs;
import org.moddedmite.modslinker.util.EquipmentDropHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityLiving.class)
public abstract class MobEquipmentMixin extends EntityLivingBase {
	protected MobEquipmentMixin(World par1World) {
		super(par1World);
	}

	@Unique
	public float getDisarmingChance(ItemStack itemStack) {
		return EquipmentDropHelper.dropChance(EnchantmentHelper.getEnchantmentLevel(Enchantment.disarming, itemStack));
	}

	@Inject(method = "enchantEquipment", at = @At("HEAD"), cancellable = true)
	private void handleEnchant(ItemStack itemStack, CallbackInfo ci) {
		if (LinkerConfigs.MobEquipmentBuff.getBooleanValue()) {
			ci.cancel();
		}
	}

	@Inject(method = "addRandomArmor", at = @At("RETURN"))
	private void boostHeldWeapon(CallbackInfo ci) {
		if (!LinkerConfigs.MobEquipmentBuff.getBooleanValue()) return;
		if (this.getCurrentItemOrArmor(0) != null) return;
		if (!(ReflectHelper.dyCast(this) instanceof IMob)) return;
		if (this.getRNG().nextFloat() >= LinkerConfigs.MobHeldWeaponChance.getDoubleValue()) return;
		Item[] weapons = {Item.swordRustedIron, Item.daggerRustedIron, Item.clubWood, Item.cudgelWood, Item.shovelRustedIron};
		Item weapon = weapons[this.getRNG().nextInt(weapons.length)];
		this.setCurrentItemOrArmor(0, new ItemStack(weapon).setQuality(EnumQuality.poor).randomizeForMob(ReflectHelper.dyCast(this), true));
	}
}
