package org.moddedmite.modslinker.mixin;

import net.minecraft.EntityCreeper;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityMob;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(EntityCreeper.class)
public abstract class EntityCreeperMixin extends EntityMob {
	protected EntityCreeperMixin(World world) {
		super(world);
	}

	@Inject(method = "onUpdate",
			at = @At(value = "FIELD", target = "Lnet/minecraft/EntityCreeper;has_exploded:Z", shift = At.Shift.AFTER))
	private void applyExplosionSlowness(CallbackInfo ci) {
		if (this.worldObj.isRemote) return;
		List entities = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class,
				this.boundingBox.expand(5.0D, 5.0D, 5.0D));
		for (Object obj : entities) {
			EntityLivingBase living = (EntityLivingBase) obj;
			if (living == this) continue;
			living.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 200, 1));
		}
	}
}
