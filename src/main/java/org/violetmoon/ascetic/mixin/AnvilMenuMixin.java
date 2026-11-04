package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.violetmoon.ascetic.content.removals.module.NoExperienceModule;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.inventory.AnvilMenu;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {

	@ModifyReturnValue(method = "mayPickup", at = @At("RETURN"))
    public boolean mayPickup(boolean og) {
		return NoExperienceModule.canPickupFromAnvil(og);
    }
	
	@ModifyReturnValue(method = "getCost", at = @At("RETURN"))
    public int getCost(int og) {
		return NoExperienceModule.getAnvilDisplayedCost(og);
	}
	
}
