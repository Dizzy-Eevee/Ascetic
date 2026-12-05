package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.violetmoon.ascetic.content.removals.module.NoExperienceModule;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

@Mixin(ItemStack.class)
public class ItemStackMixin {

	@Inject(method = "enchant", at = @At("HEAD"), cancellable = true)
	private void enchant(Holder<Enchantment> enchantment, int level, CallbackInfo cbi) {
		NoExperienceModule.nixItemStackEnchant((ItemStack)(Object) this, cbi);
	}
	
}
