package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.violetmoon.ascetic.content.revamps.module.HorseSimplificationModule;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.animal.horse.AbstractHorse;

@Mixin(AbstractHorse.class)
public class AbstractHorseMixin {

	@Inject(method = "setOffspringAttributes", at = @At("RETURN"))
	private static void setOffspringAttributes(AgeableMob parent, AbstractHorse child, CallbackInfo cbi) {
		HorseSimplificationModule.setOffspringAttributes(parent, child);
	}
	
}
