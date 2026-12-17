package org.moddedmite.modslinker.mixin;

import net.minecraft.ContainerEnchantment;
import net.minecraft.EntityPlayer;
import net.minecraft.Packet;
import net.minecraft.Packet250CustomPayload;
import net.minecraft.ServerPlayer;
import net.minecraft.World;
import net.oilcake.mitelros.registry.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends EntityPlayer {

	public ServerPlayerMixin(World par1World, String par2Str) {
		super(par1World, par2Str);
	}
	
	@Inject(method = "sendPacket", at = @At("HEAD"), cancellable = true)
	private void gateEnchantDivinePrediction(Packet packet, CallbackInfo ci) {
		if (!(packet instanceof Packet250CustomPayload custom) || !"MED|Seed".equals(custom.channel)) return;
		if (!(this.openContainer instanceof ContainerEnchantment table)) return;
		World world = this.worldObj;
		if (world.getBlock(table.posX, table.posY - 1, table.posZ) != Blocks.blockEnchantPredicator
				&& world.getBlock(table.posX, table.posY, table.posZ) != Blocks.magicTable) {
			ci.cancel();
		}
	}
}
