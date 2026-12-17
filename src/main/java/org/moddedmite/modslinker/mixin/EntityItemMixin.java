package org.moddedmite.modslinker.mixin;

import net.minecraft.Entity;
import net.minecraft.EntityItem;
import net.minecraft.EntityPlayer;
import net.minecraft.World;
import net.xiaoyu233.mitemod.miteite.api.ITEItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 移除 ITE 缴械掉落物不可被玩家拾取的特性。
 */
@Mixin(EntityItem.class)
public abstract class EntityItemMixin extends Entity {
	protected EntityItemMixin(World world) {
		super(world);
	}

	@Inject(method = "onUpdate", at = @At("HEAD"))
	private void linkerAlwaysPickupable(CallbackInfo ci) {
		if ((Object) this instanceof ITEItemEntity item) {
			item.setCanBePickUpByPlayer(true);
		}
	}

	@Inject(method = "onCollideWithPlayer", at = @At("HEAD"))
	private void linkerAlwaysPickupableOnCollide(EntityPlayer player, CallbackInfo ci) {
		if ((Object) this instanceof ITEItemEntity item) {
			item.setCanBePickUpByPlayer(true);
		}
	}
}
