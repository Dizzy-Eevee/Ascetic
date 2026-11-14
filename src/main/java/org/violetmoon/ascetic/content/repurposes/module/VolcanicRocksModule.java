package org.violetmoon.ascetic.content.repurposes.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.config.DimensionConditionalBlockSet;
import org.violetmoon.ascetic.base.util.AsceticWorldgenWeights;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;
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

import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class VolcanicRocksModule extends ZetaModule {

	@Config public static DimensionConditionalBlockSet blocksToReplace = DimensionConditionalBlockSet.defaultList();
	@Config public static ClusterSizeConfig blackstoneClusters = makeNewConfig();
	@Config public static ClusterSizeConfig basaltClusters = makeNewConfig();
	
	@Config(description = "Set to false to make Blackstone generate over Basalt in an instance where both types are spawning at the same place. The default is that Basalt generates over Blackstone.")
	private static boolean basaltHasPriority = true;

	public VolcanicRocksModule() {
		CreativeRemovalModule.addModuleSafeguards(this, null, 
				Items.BLACKSTONE,
				Items.BLACKSTONE_SLAB,
				Items.BLACKSTONE_STAIRS,
				Items.BLACKSTONE_WALL,
				Items.CHISELED_POLISHED_BLACKSTONE,
				Items.CRACKED_POLISHED_BLACKSTONE_BRICKS,
				Items.POLISHED_BLACKSTONE,
				Items.POLISHED_BLACKSTONE_BRICK_SLAB,
				Items.POLISHED_BLACKSTONE_BRICK_STAIRS,
				Items.POLISHED_BLACKSTONE_BRICK_WALL,
				Items.POLISHED_BLACKSTONE_BRICKS,
				Items.POLISHED_BLACKSTONE_BUTTON,
				Items.POLISHED_BLACKSTONE_PRESSURE_PLATE,
				Items.POLISHED_BLACKSTONE_SLAB,
				Items.POLISHED_BLACKSTONE_STAIRS,
				Items.POLISHED_BLACKSTONE_WALL,
				
				Items.BASALT,
				Items.POLISHED_BASALT
		);
	}
	
	@LoadEvent
	public void setup(ZCommonSetup event) {
		int a = AsceticWorldgenWeights.VOLCANIC_ROCKS_FIRST_PASS;
		int b = AsceticWorldgenWeights.VOLCANIC_ROCKS_SECOND_PASS;
		
		WorldGenHandler.addGenerator(this, new BlockSpottingUndergroundGenerator(basaltClusters, blocksToReplace, Blocks.BASALT, Blocks.LAVA), Decoration.UNDERGROUND_DECORATION, (basaltHasPriority ? a : b));
		WorldGenHandler.addGenerator(this, new BlockSpottingUndergroundGenerator(blackstoneClusters, blocksToReplace, Blocks.BLACKSTONE, Blocks.LAVA), Decoration.UNDERGROUND_DECORATION, (basaltHasPriority ? b : a));
	}
	
	private static ClusterSizeConfig makeNewConfig() {
		return ClusterSizeConfig.builder()
				.dimensions(new DimensionConfig(false, "minecraft:overworld"))
				.biomes(CompoundBiomeConfig.fromBiomeReslocs(true, ""))
				.rarity(3)
				.horizontalSize(20)
				.verticalSize(12)
				.horizontalVariation(6)
				.verticalVariation(2)
				.minYLevel(-60)
				.maxYLevel(-10)
				.build();
	}
	
}
