package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.content.removals.module.NoMossBoneMealFarmModule;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ComposterBlock;

@Mixin(ComposterBlock.class)
public class ComposterBlockMixin {

	@Inject(method = "getValue", at = @At("HEAD"), cancellable = true)
	private static void getValue(ItemStack item, CallbackInfoReturnable<Float> cbi) {
		NoMossBoneMealFarmModule.nix(item, cbi);
	}

}
