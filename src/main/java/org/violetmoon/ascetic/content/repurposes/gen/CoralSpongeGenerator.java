package org.violetmoon.ascetic.content.repurposes.gen;

import org.violetmoon.ascetic.content.repurposes.module.CoralReefSpongesModule;
import org.violetmoon.zeta.config.type.DimensionConfig;
import org.violetmoon.zeta.world.generator.Generator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;

public class CoralSpongeGenerator extends Generator {

	public CoralSpongeGenerator(DimensionConfig dimConfig) {
		super(dimConfig);
	}

	@Override
	public void generateChunk(WorldGenRegion worldIn, ChunkGenerator generator, RandomSource rand, BlockPos chunkCorner) {
		if(rand.nextInt(CoralReefSpongesModule.chance) != 0)
			return;

		boolean placed = false;
		int triesPerStep = 10;
		
		BlockPos pos = null;
		for(int i = 0; i < triesPerStep; i++) {
			pos = chunkCorner.offset(rand.nextInt(16), generator.getSeaLevel(), rand.nextInt(16));			
			Holder<Biome> biome = getBiome(worldIn, pos, false);
			if(!CoralReefSpongesModule.biomes.canSpawn(biome))
				continue;

			if(placeOnColumn(worldIn, pos)) {
				placed = true;
				break;
			}
		}

		if(!placed)
			return;

		int count = rand.nextInt(CoralReefSpongesModule.maxPatchSize - CoralReefSpongesModule.minPatchSize) + CoralReefSpongesModule.minPatchSize;
		int tries = count * triesPerStep;
		int left = count;

		while(left > 0 && tries > 0) {
			tries--;

			int offX = rand.nextInt(CoralReefSpongesModule.spread * 2 + 1) - CoralReefSpongesModule.spread;
			int offZ = rand.nextInt(CoralReefSpongesModule.spread * 2 + 1) - CoralReefSpongesModule.spread;
			BlockPos spreadPos = pos.offset(offX, 0, offZ);

			if(placeOnColumn(worldIn, spreadPos))
				left--;
		}
	}

	private static boolean placeOnColumn(WorldGenRegion world, BlockPos startPos) {
		BlockPos placePos = getBlockPosForColumn(world, startPos);

		if(placePos == null)
			return false;

		world.setBlock(placePos, Blocks.WET_SPONGE.defaultBlockState(), 0);
		return true;
	}

	private static BlockPos getBlockPosForColumn(WorldGenRegion world, BlockPos startPos) {
		for(int i = startPos.getY(); i > 0; i--) {
			BlockPos testPos = startPos.below(i);
			if(isValidSpawn(world, testPos))
				return testPos;
		}

		return null;
	}

	private static boolean isValidSpawn(WorldGenRegion world, BlockPos pos) {
		BlockState testBlockState = world.getBlockState(pos);
		if(!testBlockState.is(Blocks.WATER) && !testBlockState.is(Blocks.SEAGRASS) && !testBlockState.is(Blocks.TALL_SEAGRASS))
			return false;

		BlockPos below = pos.below();
		BlockState belowBlockState = world.getBlockState(below);
		return belowBlockState.is(Blocks.SAND);
	}

}
