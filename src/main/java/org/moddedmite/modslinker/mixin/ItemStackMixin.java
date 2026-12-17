package org.moddedmite.modslinker.mixin;

import net.minecraft.EntityLiving;
import net.minecraft.ItemStack;
import org.moddedmite.modslinker.LinkerConfigs;
import org.moddedmite.modslinker.util.MobEquipmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class ItemStackMixin {
	@Inject(method = "randomizeForMob", at = @At("RETURN"))
	private void buffMobEquipment(EntityLiving owner, boolean mayBeEnchanted, CallbackInfoReturnable<ItemStack> cir) {
		if (!LinkerConfigs.MobEquipmentBuff.getBooleanValue()) return;
		MobEquipmentHelper.buff(cir.getReturnValue(), owner);
	}
}
