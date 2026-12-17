package org.moddedmite.modslinker.mixin;

import net.minecraft.EntityAITarget;
import net.minecraft.EntityCreature;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;
import org.moddedmite.modslinker.api.ILinkerRevive;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityAITarget.class)
public abstract class EntityAITargetMixin {
	@Shadow protected EntityCreature taskOwner;

	@Inject(method = "isSuitableTarget", at = @At("HEAD"), cancellable = true)
	private void avoidRevivePendingTarget(EntityLivingBase target, boolean par2, CallbackInfoReturnable<Boolean> cir) {
		if (isRevivePendingPlayer(target)) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "continueExecuting", at = @At("HEAD"), cancellable = true)
	private void stopTargetingRevivePendingPlayer(CallbackInfoReturnable<Boolean> cir) {
		if (this.taskOwner != null && isRevivePendingPlayer(this.taskOwner.getAttackTarget())) {
			cir.setReturnValue(false);
		}
	}

	@Unique
	private static boolean isRevivePendingPlayer(EntityLivingBase target) {
		return target instanceof EntityPlayer player
				&& player instanceof ILinkerRevive revive
				&& revive.isRevivePending();
	}
}
