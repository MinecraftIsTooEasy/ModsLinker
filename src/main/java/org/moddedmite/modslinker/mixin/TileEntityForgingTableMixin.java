package org.moddedmite.modslinker.mixin;

import net.minecraft.TileEntity;
import net.minecraft.World;
import net.xiaoyu233.mitemod.miteite.inventory.container.ForgingTableSlots;
import net.xiaoyu233.mitemod.miteite.item.recipe.ForgingRecipe;
import net.xiaoyu233.mitemod.miteite.tileentity.TileEntityForgingTable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TileEntityForgingTable.class)
public abstract class TileEntityForgingTableMixin extends TileEntity {
	@Final @Shadow private ForgingTableSlots slots;
	@Shadow private ForgingRecipe usedRecipe;
	@Shadow private int maxTime;
	@Shadow private int currentFailCheckTime;

	@Inject(method = "startForging", at = @At("RETURN"))
	private void applyForgeTime(CallbackInfoReturnable<Boolean> cir) {
		if (!cir.getReturnValue()) {
			return;
		}
		this.maxTime = this.slots.getForgingTime(this.usedRecipe);
		this.currentFailCheckTime = this.getWorldObj().rand.nextInt(this.maxTime);
	}
}
