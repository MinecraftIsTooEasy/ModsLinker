package org.moddedmite.modslinker.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.ItemStack;
import net.xiaoyu233.mitemod.miteite.inventory.container.ForgingTableSlots;
import net.xiaoyu233.mitemod.miteite.item.recipe.ForgingRecipe;
import org.moddedmite.modslinker.util.LinkerForgeHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ForgingTableSlots.class)
public abstract class ForgingTableSlotsMixin {

	@Shadow
	public abstract ItemStack getAxeItem();

	@Shadow
	public abstract ItemStack getHammerItem();

	@Inject(method = "getForgingTime", at = @At("RETURN"), cancellable = true)
	private void applyForgeTime(ForgingRecipe recipe, CallbackInfoReturnable<Integer> cir) {
		cir.setReturnValue(LinkerForgeHelper.applyForgeTime(cir.getReturnValue(), this.getAxeItem(), this.getHammerItem()));
	}

	@ModifyReturnValue(method = "getChanceOfFailure", at = @At("TAIL"))
	private int cancelForgeSuccessBonus(int original) {
		return original + LinkerForgeHelper.restoreFailureChance(this.getAxeItem(), this.getHammerItem());
	}
}
