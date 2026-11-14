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
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.event.play.entity.living.ZLivingTick;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;
import org.violetmoon.zeta.world.WorldGenHandler;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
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

	@Config public static boolean applyWaterBreathingWhenNearPrismarine = true;
	@Config public static boolean applyHasteWhenNearPrismarine = true;
	
	@LoadEvent
	public void setup(ZCommonSetup event) {
		WorldGenHandler.addGenerator(this, new BlockSpottingUndergroundGenerator(clusters, blocksToReplace, Blocks.PRISMARINE, Blocks.WATER), Decoration.UNDERGROUND_DECORATION, AsceticWorldgenWeights.PRISMARINE_CAVES);
	}
	
	@PlayEvent
	public void livingTick(ZLivingTick event) {
		if(!applyWaterBreathingWhenNearPrismarine && !applyHasteWhenNearPrismarine)
			return;
		
		if(!(event.getEntity() instanceof Player)) // TODO for testing purposes, replace with LivingEntity
			return;
		
		LivingEntity living = (LivingEntity) event.getEntity();
		if(!living.isUnderWater())
			return;
		
		if(isNearPrismarine(living)) {
			if(applyWaterBreathingWhenNearPrismarine)
				updatePotionEffect(living, MobEffects.WATER_BREATHING, 0);
			if(applyHasteWhenNearPrismarine)
				updatePotionEffect(living, MobEffects.DIG_SPEED, 2);
		}
	}
	
	private boolean isNearPrismarine(LivingEntity entity) {
		int range = 10;
		Level level = entity.level();
		BlockPos source = entity.blockPosition();
		
		for(Direction dir : Direction.values())
			for(int i = 0; i < range; i++) {
				BlockPos test = source.relative(dir, i);
				BlockState stateAt = level.getBlockState(test);
				if(stateAt.is(Blocks.PRISMARINE)) // TODO replace with tag for the prismarine blocks
					return true;
			}
		
		return false;
	}
	
	private void updatePotionEffect(LivingEntity entity, Holder<MobEffect> effect, int level) {
		MobEffectInstance instance = entity.getEffect(effect);
		
		if(instance == null || instance.getDuration() < 5)
			entity.addEffect(new MobEffectInstance(effect, 10, level, true, true, false));
	}
	
}
