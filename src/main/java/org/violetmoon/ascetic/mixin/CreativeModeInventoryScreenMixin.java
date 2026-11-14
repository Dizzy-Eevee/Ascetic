package org.violetmoon.ascetic.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.ItemStack;

@Mixin(CreativeModeInventoryScreen.class)
public class CreativeModeInventoryScreenMixin {

	@ModifyExpressionValue(method = "refreshSearchResults", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/searchtree/SearchTree;search(Ljava/lang/String;)Ljava/util/List;"))
	public List<ItemStack> modifySearch(List<ItemStack> og) {
		return CreativeRemovalModule.Client.updateCreativeSearch(og);
	}

}
