package org.moddedmite.modslinker.util;

import net.minecraft.Entity;
import net.minecraft.IBossDisplayData;

public final class EquipmentDropHelper {
	private EquipmentDropHelper() {
	}

	public static boolean isEliteOrBoss(Entity entity) {
		if (entity == null) {
			return false;
		}
		if (entity instanceof IBossDisplayData) {
			return true;
		}
		return false;
	}

	public static boolean isThresherImmune(Entity entity) {
		return isEliteOrBoss(entity);
	}

	public static float dropChance(int level) {
		return Math.min(level * 0.05F, 1.0F);
	}
}
