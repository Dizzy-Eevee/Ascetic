package org.violetmoon.ascetic.content.repurposes.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.AsceticWorldgenWeights;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;
import org.violetmoon.ascetic.content.repurposes.block.QuartzOreBlock;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.type.DimensionConfig;
import org.violetmoon.zeta.config.type.OrePocketConfig;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;
import org.violetmoon.zeta.registry.CreativeTabManager;
import org.violetmoon.zeta.world.WorldGenHandler;
import org.violetmoon.zeta.world.generator.OreGenerator;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.material.MapColor;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class OverworldQuartzOreModule extends ZetaModule {

	@Config DimensionConfig dimensions = new DimensionConfig(false, "minecraft:overworld");
	@Config OrePocketConfig orePocket = new OrePocketConfig(-50, 50, 14, 16);
	
	public static QuartzOreBlock quartzOre;
	public static QuartzOreBlock deepslateQuartzOre;
	
	public OverworldQuartzOreModule() {
		CreativeRemovalModule.addModuleSafeguards(this, null, 
			Items.QUARTZ,
			Items.DAYLIGHT_DETECTOR,
			Items.OBSERVER,
			Items.COMPARATOR,
			Items.QUARTZ_BLOCK,
			Items.QUARTZ_BRICKS,
			Items.QUARTZ_PILLAR,
			Items.QUARTZ_SLAB,
			Items.QUARTZ_STAIRS,
			Items.CHISELED_QUARTZ_BLOCK,
			Items.SMOOTH_QUARTZ,
			Items.SMOOTH_QUARTZ_SLAB,
			Items.SMOOTH_QUARTZ_STAIRS
		);
	}
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		zeta().nameChanger.changeItem(Items.QUARTZ, "item.ascetic.quartz_override", isEnabled());
	}
	
	@LoadEvent
	public void register(ZRegister event) {
        CreativeTabManager.startChain(CreativeModeTabs.NATURAL_BLOCKS, true, false, Blocks.DEEPSLATE_COPPER_ORE);
		
		quartzOre = new QuartzOreBlock("quartz_ore", this, BlockBehaviour.Properties.of().mapColor(MapColor.STONE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 3.0F));
		deepslateQuartzOre = new QuartzOreBlock("deepslate_quartz_ore", this, BlockBehaviour.Properties.ofLegacyCopy(quartzOre).mapColor(MapColor.DEEPSLATE).strength(4.5F, 3.0F).sound(SoundType.DEEPSLATE));
		
		quartzOre.setCreativeTab(CreativeModeTabs.NATURAL_BLOCKS);
		deepslateQuartzOre.setCreativeTab(CreativeModeTabs.NATURAL_BLOCKS);
		
        CreativeTabManager.endChain();
	}
	
	@LoadEvent
	public void setup(ZCommonSetup event) {
		OreGenerator stone = new OreGenerator(dimensions, orePocket, quartzOre.defaultBlockState(), (state) -> state.is(Blocks.STONE), () -> true);
		OreGenerator deepslate = new OreGenerator(dimensions, orePocket, deepslateQuartzOre.defaultBlockState(), (state) -> state.is(Blocks.DEEPSLATE), () -> true);
		
		WorldGenHandler.addGenerator(this, stone, Decoration.UNDERGROUND_ORES, AsceticWorldgenWeights.QUARTZ_ORE);
		WorldGenHandler.addGenerator(this, deepslate, Decoration.UNDERGROUND_ORES, AsceticWorldgenWeights.QUARTZ_ORE);
	}
	
}
