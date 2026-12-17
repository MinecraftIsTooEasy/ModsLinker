package org.moddedmite.modslinker.mixin.itfr;

import cn.wensc.mitemod.extreme.register.EXItemsRegistryInit;
import net.minecraft.DamageSource;
import net.minecraft.Enchantment;
import net.minecraft.EnchantmentHelper;
import net.minecraft.EntityBoneLord;
import org.moddedmite.modslinker.LinkerConfigs;
import net.minecraft.Damage;
import net.minecraft.Entity;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityPlayer;
import net.minecraft.Item;
import net.minecraft.ItemStack;
import net.minecraft.World;
import net.oilcake.mitelros.entity.boss.EntityLich;
import net.oilcake.mitelros.registry.item.Items;
import org.moddedmite.modslinker.enchantment.LinkerEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityLich.class)
public abstract class EntityLichMixin extends EntityBoneLord {
	protected EntityLichMixin(World world) {
		super(world);
	}

	@Shadow private int num_evasions;

	@ModifyConstant(method = "applyEntityAttributes", constant = @Constant(doubleValue = 75.0D))
	private double modifyLichHealth(double value) {
		return LinkerConfigs.LichHealth.getDoubleValue();
	}

	@Inject(method = "attackEntityFrom", at = @At("HEAD"), cancellable = true)
	private void disableEvasionFromPhaseCounter(Damage damage, CallbackInfoReturnable<EntityDamageResult> cir) {
		if (damage.getSource().getResponsibleEntity() instanceof EntityPlayer player) {
			ItemStack held = player.getHeldItemStack();
			if (held != null && EnchantmentHelper.getEnchantmentLevel(LinkerEnchantments.enchantmentPhaseCounter.effectId, held) > 0) {
				this.num_evasions = 0;
				cir.setReturnValue(super.attackEntityFrom(damage));
			}
		}
	}

	@Inject(method = "addRandomWeapon", at = @At("RETURN"))
	private void equipUruWeapon(CallbackInfo ci) {
		Item[] weapons = {Items.uruSword, Items.uruBattleAxe, Items.uruMorningStar, Items.uruWarHammer};
		this.setHeldItemStack(new ItemStack(weapons[this.rand.nextInt(weapons.length)]));
	}

	@Inject(method = "addRandomEquipment", at = @At("RETURN"))
	private void equipUruArmor(CallbackInfo ci) {
		this.setHelmet(uruEnchant(Items.uruHelmet));
		this.setCuirass(uruEnchant(Items.uruChestplate));
		this.setLeggings(uruEnchant(Items.uruLeggings));
		this.setBoots(uruEnchant(Items.uruBoots));
	}

	@Unique
	private static ItemStack uruEnchant(Item item) {
		ItemStack stack = new ItemStack(item);
		stack.addEnchantment(Enchantment.protection, 4);
		stack.addEnchantment(Enchantment.thorns, 3);
		return stack;
	}
	
	@Inject(method = "dropFewItems", at = @At("HEAD"))
	private void addDropVibraniumCore(boolean recently_hit_by_player, DamageSource damage_source, CallbackInfo ci) {
		if (recently_hit_by_player && this.rand.nextFloat() < 0.35F) {
			this.dropItemStack(new ItemStack(EXItemsRegistryInit.voucherCore, 1));
		}
	}
}
