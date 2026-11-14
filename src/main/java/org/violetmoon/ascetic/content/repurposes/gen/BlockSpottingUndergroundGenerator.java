package org.violetmoon.ascetic.content.repurposes.gen;

import java.util.Random;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.config.DimensionConditionalBlockSet;
import org.violetmoon.zeta.config.type.ClusterSizeConfig;
import org.violetmoon.zeta.world.generator.multichunk.ClusterBasedGenerator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;

public class BlockSpottingUndergroundGenerator extends ClusterBasedGenerator {

	private final ClusterSizeConfig config;
	private final Block block;
	private final Block testBlock;
	private final DimensionConditionalBlockSet replace;
	
	@SuppressWarnings("removal")
	public BlockSpottingUndergroundGenerator(ClusterSizeConfig clusterConfig, DimensionConditionalBlockSet replace, Block block, Block test) {
		super(clusterConfig.dimensions, () -> true, clusterConfig, Ascetic.ZETA.registry.getRegistryName(block, BuiltInRegistries.BLOCK).hashCode());
		this.config = clusterConfig;
		this.block = block;
		this.testBlock = test;
		this.replace = replace;
	}

	@Override
	public IGenerationContext createContext(BlockPos src, ChunkGenerator generator, Random random, BlockPos chunkCorner, WorldGenRegion world) {
		BlockState state = block.defaultBlockState();
		
		return new IGenerationContext() {
			
			@Override
			public boolean canPlaceAt(BlockPos pos) {
				BlockState state = world.getBlockState(pos);
				return replace.test(world.getLevel(), state.getBlock());
			}

			@Override
			public void consume(BlockPos pos) {
				world.setBlock(pos, state, 0);
			}
			
		};
	}
	
	@Override
	public BlockPos[] getSourcesInChunk(WorldGenRegion world, Random random, ChunkGenerator generator, BlockPos chunkCorner) {
		int chance = config.rarity;

		if(chance > 0 && random.nextInt(chance) == 0) {
			int tries = 5;
			
			int lower = config.minYLevel;
			int range = Math.abs(config.maxYLevel - config.minYLevel);
			
			for(int attempt = 0; attempt < tries; attempt++) {
				BlockPos pos = chunkCorner.offset(random.nextInt(16), random.nextInt(range) + lower, random.nextInt(16));
				
				Holder<Biome> biome = getBiome(world, pos, false);
				
				if(config.biomes.canSpawn(biome)) {
					MutableBlockPos testPos = pos.mutable();
					for(int i = 0; i < range; i++) {
						testPos.setY(lower + i);
						
						BlockState testState = world.getBlockState(testPos);
						
						if(testState.is(testBlock))
							return new BlockPos[] { testPos };
					}
				}
			}

		}

		return new BlockPos[0];
	}

}
