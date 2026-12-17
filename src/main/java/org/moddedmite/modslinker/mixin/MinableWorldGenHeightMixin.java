package org.moddedmite.modslinker.mixin;

import moddedmite.rustedironcore.api.world.MinableWorldGen;
import net.minecraft.World;
import net.minecraft.WorldGenMinable;
import net.oilcake.mitelros.registry.block.Blocks;
import net.xiaoyu233.fml.util.ReflectHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(MinableWorldGen.class)
public class MinableWorldGenHeightMixin extends WorldGenMinable {
	
	public MinableWorldGenHeightMixin(int par1, int par2) {
		super(par1, par2);
	}
	
	@Inject(method = "getRandomVeinHeight", at = @At("HEAD"), cancellable = true)
	private void tungstenHeight(World world, Random rand, CallbackInfoReturnable<Integer> cir) {
		if (this.getMinableBlockId() == Blocks.oreTungsten.blockID) {
			cir.setReturnValue(130 + rand.nextInt(21));
		}
	}
}
