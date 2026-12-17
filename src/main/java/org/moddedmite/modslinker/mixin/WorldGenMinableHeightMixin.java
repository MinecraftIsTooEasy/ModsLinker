package org.moddedmite.modslinker.mixin;

import net.minecraft.Block;
import net.minecraft.World;
import net.minecraft.WorldGenMinable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Random;

@Mixin(WorldGenMinable.class)
public class WorldGenMinableHeightMixin {

	@Inject(method = "getRandomVeinHeight", at = @At("HEAD"), cancellable = true)
	private void adamantiumHeight(World world, Random rand, CallbackInfoReturnable<Integer> cir) {
		if (((WorldGenMinable) (Object) this).getMinableBlockId() == Block.oreAdamantium.blockID) {
			cir.setReturnValue(130 + rand.nextInt(21));
		}
	}
}
