package org.moddedmite.modslinker.network;

import moddedmite.rustedironcore.network.PacketReader;
import net.minecraft.ResourceLocation;
import net.xiaoyu233.fml.FishModLoader;
import org.moddedmite.modslinker.ModsLinker;
import org.moddedmite.modslinker.network.packet.C2SReviveChoice;
import org.moddedmite.modslinker.network.packet.S2COpenReviveChoice;

public final class LinkerNetwork {

	public static final ResourceLocation OPEN_REVIVE_CHOICE = new ResourceLocation(ModsLinker.MOD_ID, "open_revive_choice");
	public static final ResourceLocation REVIVE_CHOICE = new ResourceLocation(ModsLinker.MOD_ID, "revive_choice");

	private LinkerNetwork() {
	}

	public static void init() {
		if (!FishModLoader.isServer()) {
			PacketReader.registerClientPacketReader(OPEN_REVIVE_CHOICE, S2COpenReviveChoice::new);
		}
		PacketReader.registerServerPacketReader(REVIVE_CHOICE, C2SReviveChoice::new);
	}
}
