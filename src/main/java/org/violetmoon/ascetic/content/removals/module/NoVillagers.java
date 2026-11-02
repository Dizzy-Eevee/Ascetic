package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZAddReloadListener;
import org.violetmoon.zeta.event.play.entity.ZEntityJoinLevel;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.OreFeatures;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoVillagers extends ZetaModule {

	@Config public static boolean alsoDisableEmeralds = true;

	@PlayEvent
	public void onSpawn(ZEntityJoinLevel event) {
		Entity e = event.getEntity();
		if(e instanceof Villager || e instanceof ZombieVillager) {
			event.cancel();
			
			BlockPos pos = e.blockPosition();
			for(int x = -100; x < 100; x++)
				for(int y = -20; y < 20; y++)
					for(int z = -100; z < 100; z++) {
						BlockPos test = pos.offset(x, y, z);
						BlockState state = e.level().getBlockState(test);
						if(state.getBlock() == Blocks.EMERALD_ORE)
							System.out.println("emerald exists at " + test);
					}
		}
	}
	
	@PlayEvent
	public final void onServerReload(ZAddReloadListener e) {
		ConfiguredFeature<?, ?> emeraldFeature = e.getRegistryAccess()
				.registry(Registries.CONFIGURED_FEATURE)
				.flatMap(reg -> reg.getOptional(OreFeatures.ORE_EMERALD))
				.orElse(null);

		if(emeraldFeature == null || !(emeraldFeature.config() instanceof OreConfiguration oreConfig))
			return; // Maybe we interacted with the RegistryAccess too early?

		if(isEnabled() && alsoDisableEmeralds)
			oreConfig.size = 0;
	}
	
}
