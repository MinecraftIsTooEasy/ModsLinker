package org.moddedmite.modslinker.mixin.itfr;

import cn.wensc.mitemod.extreme.register.EXItemsRegistryInit;
import net.minecraft.EntityPlayer;
import net.minecraft.ItemStack;
import net.oilcake.mitelros.item.ItemLootPack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemLootPack.class)
public class ItemLootPackMixin {

	@Inject(method = "onItemRightClick", at = @At("RETURN"))
	private void addVibraniumCore(EntityPlayer player, float partialTick, boolean ctrlIsDown, CallbackInfoReturnable<Boolean> cir) {
		if (player.onServer() && player.getRNG().nextFloat() < 0.35F) {
			player.inventory.addItemStackToInventoryOrDropIt(new ItemStack(EXItemsRegistryInit.voucherCore, 1));
		}
	}
}
