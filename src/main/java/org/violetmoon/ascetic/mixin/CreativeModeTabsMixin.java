package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.violetmoon.ascetic.content.removals.module.NoStructuresModule;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;

@Mixin(CreativeModeTabs.class)
public class CreativeModeTabsMixin {

	@Inject(method = "generatePotionEffectTypes", at = @At("HEAD"), cancellable = true)
	private static void generatePotionEffectTypes(CreativeModeTab.Output output, HolderLookup<Potion> potions, Item item, CreativeModeTab.TabVisibility tabVisibility, FeatureFlagSet requiredFeatures, CallbackInfo cbi) {
		NoStructuresModule.nixCreativePotions(output, potions, item, tabVisibility, requiredFeatures, cbi);
	}

}
