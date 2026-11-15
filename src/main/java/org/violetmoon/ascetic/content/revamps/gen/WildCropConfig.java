package org.violetmoon.ascetic.content.revamps.gen;

import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.type.CompoundBiomeConfig;
import org.violetmoon.zeta.config.type.DimensionConfig;
import org.violetmoon.zeta.config.type.IConfigType;

public class WildCropConfig implements IConfigType {

	@Config public int rarity;
	@Config public int blockCountMin;
	@Config public int blockCountMax;
	@Config public int spread;
	@Config public int maxHeight;
	@Config public int minHeight;
	
	@Config public DimensionConfig dimensions = DimensionConfig.overworld(false);
	@Config public CompoundBiomeConfig biomes;
	
	public WildCropConfig(int rarity, int blockCountMin, int blockCountMax, int spread, int minHeight, int maxHeight, CompoundBiomeConfig biomes) {
		this.rarity = rarity;
		this.blockCountMin = blockCountMin;
		this.blockCountMax = blockCountMax;
		this.spread = spread;	
		this.minHeight = minHeight;
		this.maxHeight = maxHeight;
		this.biomes = biomes;
	}
	
} 
