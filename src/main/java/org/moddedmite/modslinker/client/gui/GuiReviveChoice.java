package org.moddedmite.modslinker.client.gui;

import moddedmite.rustedironcore.network.Network;
import net.minecraft.GuiButton;
import net.minecraft.GuiScreen;
import org.moddedmite.modslinker.network.packet.C2SReviveChoice;

public class GuiReviveChoice extends GuiScreen {

	private static final int BUTTON_DIE = 1;
	private static final int AUTO_REVIVE_TICKS = 1200;

	private int openTicks;

	@Override
	public void initGui() {
		this.openTicks = 0;
		this.buttonList.add(new GuiButton(BUTTON_DIE, this.width / 2 - 75, this.height / 2 + 30, 150, 20, "接受死亡"));
	}

	@Override
	protected void actionPerformed(GuiButton button) {
		if (button.id == BUTTON_DIE) {
			Network.sendToServer(new C2SReviveChoice(false));
			this.mc.displayGuiScreen(null);
		}
	}

	@Override
	public void updateScreen() {
		super.updateScreen();
		if (++this.openTicks >= AUTO_REVIVE_TICKS) {
			this.mc.displayGuiScreen(null);
		}
	}

	@Override
	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		this.drawDefaultBackground();
		int remainingSeconds = Math.max(0, AUTO_REVIVE_TICKS / 20 - this.openTicks / 20);
		this.drawCenteredString(this.fontRenderer, "复活传送阵", this.width / 2, this.height / 2 - 60, 0xFFD700);
		this.drawCenteredString(this.fontRenderer, "你受到了致命伤害", this.width / 2, this.height / 2 - 35, 0xFFFFFF);
		this.drawCenteredString(this.fontRenderer, "等待 " + remainingSeconds + " 秒后将自动激活传送阵", this.width / 2, this.height / 2 - 15, 0x55FF55);
		super.drawScreen(mouseX, mouseY, partialTicks);
	}

	@Override
	public boolean doesGuiPauseGame() {
		return false;
	}
}
