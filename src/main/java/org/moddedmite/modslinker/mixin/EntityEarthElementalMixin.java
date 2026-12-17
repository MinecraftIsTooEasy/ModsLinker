package org.moddedmite.modslinker.mixin;

import net.minecraft.Entity;
import net.minecraft.EntityAnimalWatcher;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityEarthElemental;
import net.minecraft.EntityLivingBase;
import net.minecraft.Potion;
import net.minecraft.PotionEffect;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityEarthElemental.class)
public abstract class EntityEarthElementalMixin extends EntityAnimalWatcher {
	protected EntityEarthElementalMixin(World world) {
		super(world);
	}

	@Inject(method = "attackEntityAsMob", at = @At("RETURN"))
	private void applyMiningFatigue(Entity target, CallbackInfoReturnable<EntityDamageResult> cir) {
		if (this.worldObj.isRemote) return;
		EntityDamageResult result = cir.getReturnValue();
		if (result == null || !result.entityWasNegativelyAffected()) return;
		if (target instanceof EntityLivingBase living) {
			living.addPotionEffect(new PotionEffect(Potion.digSlowdown.id, 200, 1));
		}
	}
}
