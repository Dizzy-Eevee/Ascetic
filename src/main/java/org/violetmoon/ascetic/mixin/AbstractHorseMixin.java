package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.content.revamps.module.HorseSimplificationModule;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.horse.AbstractHorse;

@Mixin(AbstractHorse.class)
public class AbstractHorseMixin {

	@Inject(method = "setOffspringAttributes", at = @At("RETURN"))
	private void setOffspringAttributes(AgeableMob parent, AbstractHorse child, CallbackInfo cbi) {
		HorseSimplificationModule.unrandomizeAttributes(child);
	}
	
	@Inject(method = "finalizeSpawn(Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/world/entity/MobSpawnType;Lnet/minecraft/world/entity/SpawnGroupData;)Lnet/minecraft/world/entity/SpawnGroupData; ", at = @At("RETURN"))
	private void finalizeSpawn(CallbackInfoReturnable<SpawnGroupData> cbi) {
		AbstractHorse horse = (AbstractHorse) (Object) this;
		HorseSimplificationModule.unrandomizeAttributes(horse);
	}
	
}
