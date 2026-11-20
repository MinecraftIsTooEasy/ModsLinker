package org.moddedmite.modslinker.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.ContainerRepair;
import net.minecraft.Enchantment;
import net.minecraft.EnchantmentHelper;
import net.minecraft.Item;
import net.minecraft.NBTTagCompound;
import net.minecraft.NBTTagList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(ContainerRepair.class)
public class ContainerRepairMixin {

//	@WrapOperation(method = "updateRepairOutput", at = @At(value = "INVOKE", target = "Lnet/minecraft/EnchantmentHelper;hasValidEnchantmentForItem(Lnet/minecraft/NBTTagList;Lnet/minecraft/Item;)Z"))
//	private static boolean lsafeHasValidEnchantmentForItem(NBTTagList tag, Item item, Operation<Boolean> original) {
//		for (int i = 0; i < tag.tagCount(); ++i) {
//			NBTTagCompound compound = (NBTTagCompound) tag.tagAt(i);
//			int id = compound.getShort("id");
//			if (id < 0 || id >= Enchantment.enchantmentsList.length) continue;
//			Enchantment enchantment = Enchantment.enchantmentsList[id];
//			if (enchantment != null && enchantment.canEnchantItem(item)) {
//				return true;
//			}
//		}
//		return false;
//	}
//
//	@ModifyExpressionValue(method = "updateRepairOutput",
//			at = @At(value = "INVOKE", target = "Lnet/minecraft/EnchantmentHelper;getEnchantmentsMapFromTags(Lnet/minecraft/NBTTagList;)Ljava/util/Map;"))
//	private static Map<Integer, Integer> linker$dropUnknownEnchantments(Map<Integer, Integer> original) {
//		Map<Integer, Integer> filtered = new LinkedHashMap<>();
//		for (Map.Entry<Integer, Integer> entry : original.entrySet()) {
//			int id = entry.getKey();
//			if (id >= 0 && id < Enchantment.enchantmentsList.length && Enchantment.enchantmentsList[id] != null) {
//				filtered.put(id, entry.getValue());
//			}
//		}
//		return filtered;
//	}
}
