package org.violetmoon.ascetic.content.repurposes.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.config.DimensionConditionalBlockSet;
import org.violetmoon.ascetic.base.util.AsceticWorldgenWeights;
import org.violetmoon.ascetic.content.repurposes.gen.BlockSpottingUndergroundGenerator;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.type.ClusterSizeConfig;
import org.violetmoon.zeta.config.type.CompoundBiomeConfig;
import org.violetmoon.zeta.config.type.DimensionConfig;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;
import org.violetmoon.zeta.world.WorldGenHandler;

import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class PrismarineCavesModule extends ZetaModule {
	
	@Config public static DimensionConditionalBlockSet blocksToReplace = DimensionConditionalBlockSet.defaultListPlus("minecraft:gravel");

	@Config public static ClusterSizeConfig clusters = ClusterSizeConfig.builder()
			.dimensions(new DimensionConfig(false, "minecraft:overworld"))
			.biomes(CompoundBiomeConfig.fromBiomeTags(true, BiomeTags.HAS_OCEAN_MONUMENT))
			.rarity(10)
			.horizontalSize(40)
			.verticalSize(20)
			.horizontalVariation(12)
			.verticalVariation(6)
			.minYLevel(0)
			.maxYLevel(40)
			.build();

	@LoadEvent
	public void setup(ZCommonSetup event) {
		WorldGenHandler.addGenerator(this, new BlockSpottingUndergroundGenerator(clusters, blocksToReplace, Blocks.PRISMARINE, Blocks.WATER), Decoration.UNDERGROUND_DECORATION, AsceticWorldgenWeights.PRISMARINE_CAVES);
	}
	
}
