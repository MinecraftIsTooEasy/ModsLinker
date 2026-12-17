package org.moddedmite.modslinker.network.packet;

import moddedmite.rustedironcore.network.Packet;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.EntityPlayer;
import net.minecraft.ResourceLocation;
import org.moddedmite.modslinker.api.ILinkerRevive;
import org.moddedmite.modslinker.network.LinkerNetwork;

public class C2SReviveChoice implements Packet {

	private final boolean waitInPlace;

	public C2SReviveChoice(boolean waitInPlace) {
		this.waitInPlace = waitInPlace;
	}

	public C2SReviveChoice(PacketByteBuf packetByteBuf) {
		this(packetByteBuf.readBoolean());
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
		packetByteBuf.writeBoolean(this.waitInPlace);
	}

	@Override
	public void apply(EntityPlayer player) {
		if (player instanceof ILinkerRevive revive) {
			revive.resolveRevive(this.waitInPlace);
		}
	}

	@Override
	public ResourceLocation getChannel() {
		return LinkerNetwork.REVIVE_CHOICE;
	}
}
