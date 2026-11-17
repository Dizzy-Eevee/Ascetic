package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.content.removals.module.NoExperienceModule;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;

@Mixin(EnchantRandomlyFunction.class)
public class EnchantRandomlyFunctionMixin {

	@Inject(method = "run", at = @At("HEAD"), cancellable = true)
	private void run(ItemStack stack, LootContext context, CallbackInfoReturnable<ItemStack> cbi) {
		NoExperienceModule.nixLootEnchanting(stack, cbi);
	}
	
}
