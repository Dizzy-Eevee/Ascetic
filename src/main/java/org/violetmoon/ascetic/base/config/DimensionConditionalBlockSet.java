package org.violetmoon.ascetic.base.config;

import java.util.List;
import java.util.function.BiPredicate;

import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.ConfigFlagManager;
import org.violetmoon.zeta.config.type.IConfigType;
import org.violetmoon.zeta.module.ZetaModule;

import com.google.common.collect.Lists;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

// mostly copy from Quark BigStoneClustersModule
public class DimensionConditionalBlockSet implements IConfigType, BiPredicate<Level, Block> {
	
	private static String[] DEFAULT_LIST = new String[] {
			"minecraft:stone", "minecraft:andesite", "minecraft:diorite", "minecraft:granite", "minecraft:tuff", "minecraft:deepslate",
			"quark:limestone", "quark:jasper", "quark:slate"
	};

	@Config(description = "Blocks that stone clusters can replace. If you want to make it so it only replaces in one dimension, do \"block|dimension\".")
	public List<String> blocks = null;

	private BiPredicate<Level, Block> blockReplacePredicate = (w, b) -> false;

	public DimensionConditionalBlockSet(String... values) {
		this(Lists.newArrayList(values));
	}
	
	public DimensionConditionalBlockSet(List<String> values) {
		blocks = values;
	}
	
	public static DimensionConditionalBlockSet defaultList() {
		return new DimensionConditionalBlockSet(DEFAULT_LIST);
	}
	
	public static DimensionConditionalBlockSet defaultListPlus(String... extras) {
		List<String> list = Lists.newArrayList(DEFAULT_LIST);
		List<String> extrasList = Lists.newArrayList(extras);
		
		list.addAll(0, extrasList);
		
		return new DimensionConditionalBlockSet(list);
	}
	
	@Override
	public boolean test(Level level, Block block) {
		return blockReplacePredicate.test(level, block);
	}

	@Override
	public void onReload(ZetaModule module, ConfigFlagManager flagManager) {
		blockReplacePredicate = (b, w) -> false;

		for(String s : blocks) {
			String bname = s;
			String dimension = null;

			if(bname.contains("|")) {
				String[] toks = bname.split("\\|");
				bname = toks[0];
				dimension = toks[1];
			}

			String dimFinal = dimension;
			BuiltInRegistries.BLOCK.getOptional(ResourceLocation.parse(bname)).ifPresent(blockObj -> {
				if(blockObj != Blocks.AIR) {
					if(dimFinal == null)
						blockReplacePredicate = blockReplacePredicate.or((w, b) -> blockObj == b);
					else {
						blockReplacePredicate = blockReplacePredicate.or((w, b) -> {
							if(blockObj != b)
								return false;
							if(w == null)
								return false;

							return w.dimension().location().toString().equals(dimFinal);
						});
					}
				}
			});
		}
	}

}
