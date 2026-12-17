package org.moddedmite.modslinker.mixin;

import net.minecraft.EnumChatFormatting;
import net.minecraft.FontRenderer;
import net.minecraft.ItemStack;
import net.minecraft.RenderItem;
import net.minecraft.TextureManager;
import net.moddedmite.mitemod.bex.util.ColorText;
import net.xiaoyu233.mitemod.miteite.api.IUpgradableItem;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderItem.class)
public class RenderItemMixin {
	@Inject(method = "renderItemOverlayIntoGUI(Lnet/minecraft/FontRenderer;Lnet/minecraft/TextureManager;Lnet/minecraft/ItemStack;IILjava/lang/String;)V", at = @At("HEAD"))
	private void forgingGradeNumOverlay(FontRenderer fontRenderer, TextureManager textureManager, ItemStack stack, int x, int y, String str, CallbackInfo ci) {
		if (stack == null) return;
		if (stack.getItem() instanceof IUpgradableItem && stack.getTagCompound() != null) {
			int forgingGrade;
			if (stack.getTagCompound().hasKey("forging_grade") && (forgingGrade = stack.getTagCompound().getInteger("forging_grade")) != 0) {
				EnumChatFormatting color;
				if (forgingGrade <= 3) {
					color = EnumChatFormatting.GREEN;
				} else if (forgingGrade <= 5) {
					color = EnumChatFormatting.BLUE;
				} else if (forgingGrade <= 7) {
					color = EnumChatFormatting.DARK_PURPLE;
				} else if (forgingGrade <= 9) {
					color = EnumChatFormatting.GOLD;
				} else {
					color = EnumChatFormatting.RED;
				}
				String text = String.valueOf(forgingGrade);
				if (forgingGrade > 1000) {
					text = ColorText.makeColors(text);
				}
				GL11.glDisable(GL11.GL_LIGHTING);
				GL11.glDisable(GL11.GL_DEPTH_TEST);
				fontRenderer.drawStringWithShadow(text, x + 1, y - 1, color.rgb);
				GL11.glEnable(GL11.GL_LIGHTING);
				GL11.glEnable(GL11.GL_DEPTH_TEST);
			}
		}
	}
}
