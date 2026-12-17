package org.moddedmite.modslinker.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.EntityAINearestAttackableTarget;
import net.minecraft.EntityPlayer;
import org.moddedmite.modslinker.api.ILinkerRevive;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityAINearestAttackableTarget.class)
public abstract class EntityAINearestAttackableTargetMixin {
	@WrapOperation(method = "getNearestAttackableTarget",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityPlayer;isGhost()Z", ordinal = 0))
	private boolean avoidRevivePendingDigger(EntityPlayer player, Operation<Boolean> original) {
		return isRevivePending(player) || original.call(player);
	}

	@WrapOperation(method = "getNearestAttackableTarget",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityPlayer;isGhost()Z", ordinal = 1))
	private boolean avoidRevivePendingArcher(EntityPlayer player, Operation<Boolean> original) {
		return isRevivePending(player) || original.call(player);
	}

	@WrapOperation(method = "getNearestAttackableTarget",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityPlayer;isGhost()Z", ordinal = 2))
	private boolean avoidRevivePendingFilter(EntityPlayer player, Operation<Boolean> original) {
		return isRevivePending(player) || original.call(player);
	}

	@Unique
	private static boolean isRevivePending(EntityPlayer player) {
		return player instanceof ILinkerRevive revive && revive.isRevivePending();
	}
}
