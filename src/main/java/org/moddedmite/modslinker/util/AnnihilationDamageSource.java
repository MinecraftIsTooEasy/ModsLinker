package org.moddedmite.modslinker.util;

import net.minecraft.EntityDamageSource;
import net.minecraft.EntityLivingBase;

public class AnnihilationDamageSource extends EntityDamageSource {

	public AnnihilationDamageSource(EntityLivingBase attacker) {
		super("mob", attacker);
		this.setAbsolute();
	}
}
