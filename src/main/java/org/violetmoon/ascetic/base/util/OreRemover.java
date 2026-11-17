package org.violetmoon.ascetic.base.util;

import org.violetmoon.zeta.event.load.ZAddReloadListener;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

public class OreRemover {

	public static void removeOre(ZAddReloadListener event, ResourceKey<ConfiguredFeature<?, ?>> featureKey) {
		ConfiguredFeature<?, ?> feature = event.getRegistryAccess()
				.registry(Registries.CONFIGURED_FEATURE)
				.flatMap(reg -> reg.getOptional(featureKey))
				.orElse(null);

		if(feature == null || !(feature.config() instanceof OreConfiguration oreConfig))
			return; // Maybe we interacted with the RegistryAccess too early?
		
		oreConfig.size = 0;
	}
	
}
