package org.moddedmite.modslinker.mixin;

import cn.wensc.mitemod.extreme.api.IEXPlayer;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import moddedmite.rustedironcore.network.Network;
import net.minecraft.Damage;
import net.minecraft.DamageSource;
import net.minecraft.EnchantmentHelper;
import net.minecraft.Entity;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemStack;
import net.minecraft.ServerPlayer;
import net.xiaoyu233.mitemod.miteite.item.enchantment.MITEITEEnchantmentRegistryInit;
import net.xiaoyu233.mitemod.miteite.util.Configs;
import org.moddedmite.modslinker.api.ILinkerRevive;
import org.moddedmite.modslinker.network.packet.S2COpenReviveChoice;
import org.moddedmite.modslinker.util.AnnihilationDamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Damage.class)
public abstract class DamageApplyMixin {

	@Shadow
	public abstract boolean isAbsolute();

	@Shadow
	public abstract DamageSource getSource();

	@WrapOperation(method = "applyTargetDefenseModifiers",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityPlayer;isBlocking()Z"))
	private boolean blockChance(EntityPlayer player, Operation<Boolean> original) {
		boolean blocking = original.call(player);
		if (!blocking) {
			return false;
		}
		if (hasDefence(player.getHeldItemStack())) {
			return true;
		}
		if (!Configs.GameMechanics.PLAYER_ENCHANT_DEFENSE.get()) {
			return player.getRNG().nextFloat() < 0.25F;
		}
		return true;
	}

	@Inject(method = "applyTargetDefenseModifiers", at = @At("RETURN"), cancellable = true)
	private void defenceAndRevive(EntityLivingBase target, EntityDamageResult result, CallbackInfoReturnable<Float> cir) {
		if (!(target instanceof EntityPlayer player) || player.worldObj.isRemote) {
			return;
		}
		float amount = cir.getReturnValueF();

		if (this.isAbsolute() && player.isBlocking() && hasDefence(player.getHeldItemStack())) {
			Entity responsible = this.getSource().getResponsibleEntity();
			if (responsible instanceof EntityLivingBase && !(responsible instanceof EntityPlayer)) {
				cir.setReturnValue(0.0F);
				return;
			}
		}


		if (!(player instanceof IEXPlayer ex) || !(player instanceof ServerPlayer serverPlayer)) {
			return;
		}
		if (ex.getSpawnStoneWorldId() == -999) {
			return;
		}
		if (amount < player.getHealth() + player.getAbsorptionAmount()) {
			return;
		}

		ILinkerRevive revive = (ILinkerRevive) player;
		if (!revive.isRevivePending()) {
			revive.queueReviveChoice();
			Network.sendToClient(serverPlayer, new S2COpenReviveChoice());
		}
		cir.setReturnValue(0.0F);
	}

	private static boolean hasDefence(ItemStack stack) {
		return stack != null && EnchantmentHelper.hasEnchantment(stack, MITEITEEnchantmentRegistryInit.DEFENCED);
	}
}
