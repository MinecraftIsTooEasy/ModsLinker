package org.moddedmite.modslinker.mixin.ite;

import net.minecraft.Damage;
import net.minecraft.Entity;
import net.minecraft.EntityDamageResult;
import net.minecraft.EntityPlayer;
import net.minecraft.EntitySkeleton;
import net.minecraft.ItemStack;
import net.minecraft.World;
import net.moddedmite.mitemod.bex.register.BEXEnchantments;
import net.xiaoyu233.mitemod.miteite.entity.EntityAnnihilationSkeleton;
import org.moddedmite.modslinker.util.AnnihilationDamageSource;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(EntityAnnihilationSkeleton.class)
public abstract class EntityAnnihilationSkeletonMixin extends EntitySkeleton {

	protected EntityAnnihilationSkeletonMixin(World world) {
		super(world);
	}

	@Override
	public EntityDamageResult attackEntityAsMob(Entity target) {
		if (!(target instanceof EntityPlayer player) || player.worldObj.isRemote) {
			return super.attackEntityAsMob(target);
		}
		if (player.isImmuneByGrace()) {
			return null;
		}
		if (hasUnassailable(player)) {
			return null;
		}
		float health = player.getHealth();
		if (health <= 1.0F) {
			return null;
		}
		float damage = Math.min(health * 0.5F, health - 1.0F);
		if (damage < 2F) {
			return null;
		}
		return player.attackEntityFrom(new Damage(new AnnihilationDamageSource(this), damage));
	}

	private static boolean hasUnassailable(EntityPlayer player) {
		for (ItemStack stack : player.getWornItems()) {
			if (stack != null && stack.hasEnchantment(BEXEnchantments.enchantmentUnassailable, false)) {
				return true;
			}
		}
		return false;
	}
}
