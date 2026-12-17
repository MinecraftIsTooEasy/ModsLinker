package org.moddedmite.modslinker.util;

import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityPlayer;

public class PursuitDamageSource extends DamageSource {
	private final EntityPlayer attacker;

	public PursuitDamageSource(EntityPlayer attacker) {
		super("pursuit");
		this.attacker = attacker;
		this.setAbsolute();
	}

	@Override
	public Entity getResponsibleEntity() {
		return this.attacker;
	}
}
