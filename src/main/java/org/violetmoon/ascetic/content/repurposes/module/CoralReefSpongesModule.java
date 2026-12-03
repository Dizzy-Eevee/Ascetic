package org.violetmoon.ascetic.content.repurposes.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.AsceticWorldgenWeights;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;
import org.violetmoon.ascetic.content.repurposes.gen.CoralSpongeGenerator;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.type.CompoundBiomeConfig;
import org.violetmoon.zeta.config.type.DimensionConfig;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;
import org.violetmoon.zeta.world.WorldGenHandler;

import net.minecraft.world.item.Items;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class CoralReefSpongesModule extends ZetaModule {

	@Config public static DimensionConfig dimensions = DimensionConfig.overworld(false);
	@Config public static CompoundBiomeConfig biomes = CompoundBiomeConfig.fromBiomeReslocs(false, "minecraft:warm_ocean");
	
	@Config public static int chance = 8;
	@Config public static int minPatchSize = 6;
	@Config public static int maxPatchSize = 10;
	@Config public static int spread = 5;
	
	public CoralReefSpongesModule() {
		CreativeRemovalModule.addModuleSafeguards(this, null, 
				Items.SPONGE,
				Items.WET_SPONGE
		);
	}
	
	@LoadEvent
	public void setup(ZCommonSetup event) {
		WorldGenHandler.addGenerator(this, new CoralSpongeGenerator(dimensions), Decoration.VEGETAL_DECORATION, AsceticWorldgenWeights.CORAL_SPONGE);
	}
	
}
