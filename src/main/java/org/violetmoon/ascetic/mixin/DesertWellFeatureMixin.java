package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.content.removals.module.NoStructuresModule;

import net.minecraft.world.level.levelgen.feature.DesertWellFeature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

@Mixin(DesertWellFeature.class)
public class DesertWellFeatureMixin {

	@Inject(method = "place", at = @At("HEAD"), cancellable = true)
	public void place(FeaturePlaceContext<NoneFeatureConfiguration> context, CallbackInfoReturnable<Boolean> cbi) {
		NoStructuresModule.nixWells(cbi);
	}
	
}
