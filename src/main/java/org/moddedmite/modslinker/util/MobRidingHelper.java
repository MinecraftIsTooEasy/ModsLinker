package org.moddedmite.modslinker.util;

import net.minecraft.Entity;
import net.minecraft.EntityArachnid;
import net.minecraft.EntityCaveSpider;
import net.minecraft.EntityDemonSpider;
import net.minecraft.EntityLiving;
import net.minecraft.EntitySkeleton;
import net.minecraft.EntitySpider;
import net.minecraft.World;
import net.moddedmite.mitemod.bex.entity.EntitySpiderQueen;
import net.oilcake.mitelros.entity.mob.EntityClusterSpider;
import net.oilcake.mitelros.entity.mob.EntitySpiderKing;
import org.moddedmite.modslinker.LinkerConfigs;

public final class MobRidingHelper {

	private static final int MAX_SPIDER_STACK = 5;

	private static final ThreadLocal<Integer> SPIDER_DEPTH = ThreadLocal.withInitial(() -> 0);
	private static final ThreadLocal<Boolean> SUPPRESS_SPIDER_CHAIN = ThreadLocal.withInitial(() -> false);

	private MobRidingHelper() {
	}

	public static void onSpawn(Entity entity) {
		if (!(entity instanceof EntityLiving living)) {
			return;
		}
		World world = living.worldObj;
		if (world == null || world.isRemote || !world.isUnderworld()) {
			return;
		}
		if (living.ridingEntity != null || living.riddenByEntity != null) {
			return;
		}

		if (living instanceof EntitySkeleton) {
			if (world.rand.nextInt(100) < LinkerConfigs.SkeletonRideSpiderChance.getIntegerValue()) {
				rideOnSpider(living, world);
			}
			return;
		}

		if (living instanceof EntityArachnid arachnid) {
			if (SUPPRESS_SPIDER_CHAIN.get()) {
				return;
			}
			int depth = SPIDER_DEPTH.get();
			if (depth >= MAX_SPIDER_STACK - 1) {
				return;
			}
			int chance = Math.min(LinkerConfigs.SpiderRideSpiderChance.getIntegerValue(), 20);
			if (world.rand.nextInt(100) < chance) {
				rideChain(arachnid, world, depth);
			}
		}
	}

	private static void rideOnSpider(EntityLiving rider, World world) {
		EntityArachnid mount = createSpider(world);
		mount.setPosition(rider.posX, rider.posY, rider.posZ);
		mount.rotationYaw = rider.rotationYaw;
		SUPPRESS_SPIDER_CHAIN.set(true);
		try {
			if (world.spawnEntityInWorld(mount)) {
				mount.onSpawnWithEgg(null);
				rider.mountEntity(mount);
			}
		} finally {
			SUPPRESS_SPIDER_CHAIN.set(false);
		}
	}

	private static void rideChain(EntityArachnid rider, World world, int depth) {
		EntityArachnid mount = createSameSpider(rider, world);
		if (mount == null) {
			return;
		}
		mount.setPosition(rider.posX, rider.posY, rider.posZ);
		mount.rotationYaw = rider.rotationYaw;
		SPIDER_DEPTH.set(depth + 1);
		try {
			if (world.spawnEntityInWorld(mount)) {
				mount.onSpawnWithEgg(null);
				rider.mountEntity(mount);
			}
		} finally {
			SPIDER_DEPTH.set(depth);
		}
	}

	private static EntityArachnid createSameSpider(EntityArachnid rider, World world) {
		try {
			return (EntityArachnid) rider.getClass().getConstructor(World.class).newInstance(world);
		} catch (ReflectiveOperationException e) {
			return null;
		}
	}

	private static EntityArachnid createSpider(World world) {
		int roll = world.rand.nextInt(100);
		if (roll < 40) {
			return new EntityDemonSpider(world);
		}
		if (roll < 65) {
			return new EntitySpiderQueen(world);
		}
		if (roll < 80) {
			return new EntitySpiderKing(world);
		}
		if (roll < 90) {
			return new EntityClusterSpider(world);
		}
		if (roll < 96) {
			return new EntityCaveSpider(world);
		}
		return new EntitySpider(world);
	}
}
