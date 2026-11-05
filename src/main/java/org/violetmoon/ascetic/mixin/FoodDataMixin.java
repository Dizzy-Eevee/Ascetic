package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.violetmoon.ascetic.content.revamps.module.NewHungerSystemModule;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;

@Mixin(FoodData.class)
public class FoodDataMixin {

	@Inject(method = "tick", at = @At("HEAD"), cancellable = true)
	private void tick(Player player, CallbackInfo cbi) {
		FoodData data = (FoodData) (Object) this;
		if(NewHungerSystemModule.tickHungerSystem(player, data))
			cbi.cancel();
	}
	
}
