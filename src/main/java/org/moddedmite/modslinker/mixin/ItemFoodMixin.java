package org.moddedmite.modslinker.mixin;

import net.minecraft.EntityPlayer;
import net.minecraft.Item;
import net.minecraft.ItemFood;
import net.minecraft.ItemStack;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemFood.class)
public class ItemFoodMixin {

	@Inject(method = "onEaten", at = @At("RETURN"))
	private void breadNausea(ItemStack itemStack, World world, EntityPlayer player, CallbackInfo ci) {
		if (world.isRemote) {
			return;
		}
		if ((Object) this == Item.bread && player.getRNG().nextFloat() < 0.05F) {
			player.addPotionEffect(new PotionEffect(Potion.confusion.id, 1200, 0));
		}
	}
}
