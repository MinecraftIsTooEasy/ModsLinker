package org.moddedmite.modslinker.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.EntityPlayer;
import net.minecraft.World;
import org.moddedmite.modslinker.api.ILinkerRevive;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(World.class)
public abstract class WorldMixin {
	@WrapOperation(method = "getClosestVulnerablePlayer",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/EntityPlayer;isImmuneByGrace()Z"))
	private boolean avoidRevivePendingPlayer(EntityPlayer player, Operation<Boolean> original) {
		return original.call(player)
				|| (player instanceof ILinkerRevive revive && revive.isRevivePending());
	}
}
