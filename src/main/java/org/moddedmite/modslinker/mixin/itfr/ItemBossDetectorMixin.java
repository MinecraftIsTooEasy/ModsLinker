package org.moddedmite.modslinker.mixin.itfr;

import net.minecraft.DamageSource;
import net.minecraft.Entity;
import net.minecraft.EntityPlayer;
import net.minecraft.ServerPlayer;
import net.minecraft.Vec3;
import net.minecraft.WorldServer;
import net.moddedmite.mitemod.bex.entity.EntitySkeletonBoss;
import net.oilcake.mitelros.entity.boss.EntityLich;
import net.oilcake.mitelros.item.ItemBossDetector;
import net.oilcake.mitelros.network.ITFNetwork;
import net.oilcake.mitelros.network.packets.S2CSetGlowing;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(ItemBossDetector.class)
public abstract class ItemBossDetectorMixin {

	@Inject(method = "onItemRightClick", at = @At("HEAD"), cancellable = true)
	private void detectBoss(EntityPlayer player, float partial_tick, boolean ctrl_is_down, CallbackInfoReturnable<Boolean> cir) {
		if (player.onServer()) {
			double range = 48.0D;
			Entity target = this.first(player, EntityLich.class, range);
			if (target == null) {
				target = this.first(player, EntitySkeletonBoss.class, range);
			}
			if (target != null) {
				player.makeSound("random.orb", 0.1F, 0.5F);
				ITFNetwork.sendToClient((ServerPlayer) player, new S2CSetGlowing(target.entityId, 60));
				this.spawnParticles(player.getWorldServer(), player.posX, player.posY, player.posZ, target.posX, target.posY, target.posZ);
			} else {
				player.makeSound("mob.villager.no");
			}
			if (!player.isPlayerInCreative()) {
				player.tryDamageHeldItem(DamageSource.generic, 1);
			}
		}
		cir.setReturnValue(true);
	}

	@Unique
	private Entity first(EntityPlayer player, Class<? extends Entity> type, double range) {
		List<?> found = player.getEntityWorld().getEntitiesWithinAABB(type, player.boundingBox.expand(range, range, range));
		return found.isEmpty() ? null : (Entity) found.get(0);
	}

	@Unique
	private void spawnParticles(WorldServer worldServer, double startX, double startY, double startZ, double endX, double endY, double endZ) {
		Vec3 normalize = Vec3.createVectorHelper(endX - startX, endY - startY, endZ - startZ).normalize();
		for (int i = 1; i <= 5; i++) {
			double scale = i * 1.5D;
			worldServer.playAuxSFX(2005, (int) (startX + scale * normalize.xCoord), (int) (startY), (int) (startZ + scale * normalize.zCoord), 0);
		}
	}
}
