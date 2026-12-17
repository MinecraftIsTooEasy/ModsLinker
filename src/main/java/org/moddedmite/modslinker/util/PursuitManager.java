package org.moddedmite.modslinker.util;

import moddedmite.rustedironcore.api.event.listener.ITickListener;
import net.minecraft.Damage;
import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.EntityPlayer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public final class PursuitManager implements ITickListener {
	public static final PursuitManager INSTANCE = new PursuitManager();

	private static final int DELAY_TICKS = 20;

	private final Map<EntityLivingBase, List<Pending>> pending = new WeakHashMap<>();

	private PursuitManager() {
	}

	public static void schedule(EntityPlayer attacker, EntityLivingBase target, float damage) {
		INSTANCE.pending.computeIfAbsent(target, k -> new ArrayList<>())
				.add(new Pending(attacker, damage, DELAY_TICKS));
	}

	@Override
	public void onEntityTick(Entity entity) {
		if (!(entity instanceof EntityLivingBase target)) {
			return;
		}
		List<Pending> list = this.pending.get(target);
		if (list == null) {
			return;
		}
		if (target.worldObj == null || target.worldObj.isRemote) {
			return;
		}
		Iterator<Pending> iterator = list.iterator();
		while (iterator.hasNext()) {
			Pending pursuit = iterator.next();
			if (target.isDead || !target.isEntityAlive()) {
				iterator.remove();
				continue;
			}
			if (--pursuit.ticksRemaining <= 0) {
				iterator.remove();
				apply(target, pursuit);
			}
		}
		if (list.isEmpty()) {
			this.pending.remove(target);
		}
	}

	private static void apply(EntityLivingBase target, Pending pursuit) {
		if (target.worldObj == null || target.worldObj.isRemote || target.isDead || !target.isEntityAlive()) {
			return;
		}
		target.hurtResistantTime = 0;
		target.attackEntityFrom(new Damage(new PursuitDamageSource(pursuit.attacker), pursuit.damage));
	}

	private static final class Pending {
		private final EntityPlayer attacker;
		private final float damage;
		private int ticksRemaining;

		private Pending(EntityPlayer attacker, float damage, int ticksRemaining) {
			this.attacker = attacker;
			this.damage = damage;
			this.ticksRemaining = ticksRemaining;
		}
	}
}
