package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoNetherModule extends ZetaModule {

	@Config public static String portalReplaceBlock = "minecraft:netherrack";
	
	private static boolean staticEnabled;
	private static BlockState portalReplaceBlockState;
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
		
		Block block = BuiltInRegistries.BLOCK.get(ResourceLocation.parse(portalReplaceBlock));
		if(block == null)
			block = Blocks.AIR;
		
		portalReplaceBlockState = block.defaultBlockState();
	}
	
	public static BlockState getPortalBlockState(BlockState og) {
		if(!staticEnabled)
			return og;
		return portalReplaceBlockState;
	}
	
}
