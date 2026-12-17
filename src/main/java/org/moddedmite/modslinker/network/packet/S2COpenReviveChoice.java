package org.moddedmite.modslinker.network.packet;

import moddedmite.rustedironcore.network.Packet;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.EntityPlayer;
import net.minecraft.Minecraft;
import net.minecraft.ResourceLocation;
import org.moddedmite.modslinker.client.gui.GuiReviveChoice;
import org.moddedmite.modslinker.network.LinkerNetwork;

public class S2COpenReviveChoice implements Packet {

	public S2COpenReviveChoice() {
	}

	public S2COpenReviveChoice(PacketByteBuf packetByteBuf) {
		this();
	}

	@Override
	public void write(PacketByteBuf packetByteBuf) {
	}

	@Override
	public void apply(EntityPlayer player) {
		Minecraft.getMinecraft().displayGuiScreen(new GuiReviveChoice());
	}

	@Override
	public ResourceLocation getChannel() {
		return LinkerNetwork.OPEN_REVIVE_CHOICE;
	}
}
