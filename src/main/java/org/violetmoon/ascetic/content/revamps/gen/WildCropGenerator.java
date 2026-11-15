package org.violetmoon.ascetic.content.revamps.gen;

import org.violetmoon.zeta.world.generator.Generator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;

public class WildCropGenerator extends Generator {
	
	private final WildCropConfig config;
	private final Block placeBlock;

	public WildCropGenerator(WildCropConfig config, Block placeBlock) {
		super(config.dimensions);
		this.config = config;
		this.placeBlock = placeBlock;
	}

	@Override
	public void generateChunk(WorldGenRegion worldIn, ChunkGenerator generator, RandomSource rand, BlockPos chunkCorner) {
		if(rand.nextInt(config.rarity) != 0)
			return;
		
		BlockPos horizPos = chunkCorner.offset(rand.nextInt(16), 0, rand.nextInt(16));
		int min = config.minHeight;
		int max = config.maxHeight;
		MutableBlockPos testPos = horizPos.offset(0, max, 0).mutable();
		
		if(!config.biomes.canSpawn(getBiome(worldIn, testPos, false)))
			return;
		
		for(int i = max; i >= min; i--) {
			testPos.setY(i);
			
			BlockState testState = worldIn.getBlockState(testPos);
			if(testState.is(Blocks.GRASS_BLOCK))
				placeCluster(worldIn, generator, rand, testPos);
		}
	}
	
	private void placeCluster(WorldGenRegion worldIn, ChunkGenerator generator, RandomSource rand, BlockPos source) {
		int count = rand.nextInt(config.blockCountMax - config.blockCountMin) + config.blockCountMin;
		int attempts = count * 10;
		int vertCheck = 4;
		int placed = 0;
		
		for(int i = 0; i < attempts && placed < count; i++) {
			BlockPos horizPos = source.offset(rand.nextInt(config.spread * 2 + 1) - config.spread, 0, rand.nextInt(config.spread * 2 + 1) - config.spread);
			MutableBlockPos testPos = horizPos.mutable();

			for(int j = vertCheck; j >= -vertCheck; j--) {
				testPos.setY(horizPos.getY() + j);
				
				if(worldIn.getBlockState(testPos).is(Blocks.GRASS_BLOCK) && worldIn.getBlockState(testPos.above()).canBeReplaced()) {
					worldIn.setBlock(testPos.above(), placeBlock.defaultBlockState(), 0);
					placed++;
					break;
				}
			}
		}
	}

}
