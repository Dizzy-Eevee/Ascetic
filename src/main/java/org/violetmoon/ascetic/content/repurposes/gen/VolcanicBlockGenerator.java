package org.violetmoon.ascetic.content.repurposes.gen;

import java.util.Random;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.type.ClusterSizeConfig;
import org.violetmoon.zeta.world.generator.multichunk.ClusterBasedGenerator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;

public class VolcanicBlockGenerator extends ClusterBasedGenerator {

	private final ClusterSizeConfig config;
	private final Block block;
	
	@SuppressWarnings("removal")
	public VolcanicBlockGenerator(ClusterSizeConfig clusterConfig, Block block) {
		super(clusterConfig.dimensions, () -> true, clusterConfig, Ascetic.ZETA.registry.getRegistryName(block, BuiltInRegistries.BLOCK).hashCode());
		this.config = clusterConfig;
		this.block = block;
	}

	@Override
	public IGenerationContext createContext(BlockPos src, ChunkGenerator generator, Random random, BlockPos chunkCorner, WorldGenRegion world) {
		BlockState state = block.defaultBlockState();
		
		return new IGenerationContext() {
			
			@Override
			public boolean canPlaceAt(BlockPos pos) {
				BlockState state = world.getBlockState(pos);
				return state.is(Blocks.STONE) || state.is(Blocks.DEEPSLATE);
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
						
						if(testState.is(Blocks.LAVA))
							return new BlockPos[] { testPos };
					}
				}
			}

		}

		return new BlockPos[0];
	}

	// attempt for a hard-to-trigger zeta crash regarding loading illegal chunks  
	@Override
	public Holder<Biome> getBiome(LevelAccessor world, BlockPos pos, boolean offset) {
		// dont need the logic in this context since it's always false
		BlockPos testPos = pos; //offset ? new BlockPos(pos.getX(), world.getMaxBuildHeight() - 1, pos.getZ()) : pos;
		return world.getUncachedNoiseBiome(QuartPos.fromBlock(testPos.getX()), QuartPos.fromBlock(testPos.getY()), QuartPos.fromBlock(testPos.getZ()));
	}

}
