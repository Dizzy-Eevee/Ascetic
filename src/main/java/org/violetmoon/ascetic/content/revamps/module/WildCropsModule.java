package org.violetmoon.ascetic.content.revamps.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.AsceticWorldgenWeights;
import org.violetmoon.ascetic.content.repurposes.block.WildCropBlock;
import org.violetmoon.ascetic.content.revamps.gen.WildCropConfig;
import org.violetmoon.ascetic.content.revamps.gen.WildCropGenerator;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.type.CompoundBiomeConfig;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;
import org.violetmoon.zeta.world.WorldGenHandler;

import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

@ZetaLoadModule(category = Ascetic.MODULE_REVAMPS)
public class WildCropsModule extends ZetaModule {

	// TODO impl random textures for these
	
	@Config public WildCropConfig carrot = new WildCropConfig(30, 8, 12, 4, 50, 150, 
			CompoundBiomeConfig.fromBiomeReslocs(false, "minecraft:plains", "minecraft:meadow", "minecraft:sunflower_plains"));
	
	@Config public WildCropConfig potato = new WildCropConfig(12, 4, 7, 2, 80, 150, 
			CompoundBiomeConfig.fromBiomeReslocs(false, "minecraft:windswept_hills", "minecraft:windswept_gravelly_hills", "minecraft:windswept_forest"));
	
	public static WildCropBlock wildCarrot;
	public static WildCropBlock wildPotato;
	
	@LoadEvent
	public void register(ZRegister event) {
        wildCarrot = new WildCropBlock("wild_carrot", this);
        wildPotato = new WildCropBlock("wild_potato", this);
	}
	
	@LoadEvent
	public void setup(ZCommonSetup event) {
		WorldGenHandler.addGenerator(this, new WildCropGenerator(carrot, wildCarrot), Decoration.VEGETAL_DECORATION, AsceticWorldgenWeights.WILD_CARROT);
		WorldGenHandler.addGenerator(this, new WildCropGenerator(potato, wildPotato), Decoration.VEGETAL_DECORATION, AsceticWorldgenWeights.WILD_POTATO);
	}
	
}
