package org.moddedmite.modslinker.mixin.itfr;

import net.minecraft.EntityPlayer;
import net.minecraft.ItemStack;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;
import net.oilcake.mitelros.item.ItemWine;
import net.oilcake.mitelros.registry.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemWine.class)
public class ItemWineMixin {

	@Inject(method = "onItemUseFinish", at = @At("RETURN"))
	private void wineEffects(ItemStack itemStack, World world, EntityPlayer player, CallbackInfo ci) {
		if (world.isRemote) {
			return;
		}
		if ((Object) this == Items.pulque) {
			player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 1200, 0));
		} else if ((Object) this == Items.ale) {
			player.addPotionEffect(new PotionEffect(Potion.resistance.id, 1200, 0));
		}
	}
}
