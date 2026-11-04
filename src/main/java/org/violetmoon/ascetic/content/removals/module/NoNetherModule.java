package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoNetherModule extends ZetaModule {

	@Config public static String portalReplaceBlock = "minecraft:netherrack";

	private static boolean staticEnabled;
	private static BlockState portalReplaceBlockState;

	public NoNetherModule() {
		CreativeRemovalModule.addModuleRemovals(this, null, 
				Items.PIGLIN_HEAD,
				Items.PIGLIN_SPAWN_EGG,
				Items.ZOMBIFIED_PIGLIN_SPAWN_EGG
		);
		 // TODO finish these lists
		CreativeRemovalModule.addModuleRemovals(this, () -> !portalReplaceBlock.equals("minecraft:netherrack"),
				Items.NETHERRACK
		);

		removeNetherStructureItems(this);
	}

	// also used by NoStructuresModule as both cases will result in these items being cut
	public static void removeNetherStructureItems(ZetaModule module) {
		CreativeRemovalModule.addModuleRemovals(module, null,
				// Bastion Remnant
				Items.MUSIC_DISC_PIGSTEP,
				Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE,
				Items.PIGLIN_BANNER_PATTERN,
				Items.GILDED_BLACKSTONE,

				// All Netherite Items (as Upgrade isn't available)
				Items.NETHERITE_SHOVEL,
				Items.NETHERITE_PICKAXE,
				Items.NETHERITE_AXE,
				Items.NETHERITE_HOE,
				Items.NETHERITE_SWORD,
				Items.NETHERITE_HELMET,
				Items.NETHERITE_CHESTPLATE,
				Items.NETHERITE_LEGGINGS,
				Items.NETHERITE_BOOTS,

				// Nether Fortress
				Items.BEACON,
				Items.WITHER_ROSE,
				Items.WITHER_SKELETON_SKULL,
				Items.WITHER_SKELETON_SPAWN_EGG,
				Items.WITHER_SPAWN_EGG,
				Items.NETHER_STAR,
				Items.BLAZE_POWDER,
				Items.BLAZE_ROD,
				Items.BLAZE_SPAWN_EGG,
				Items.NETHER_WART,
				Items.BREWING_STAND, // also igloo
				Items.LINGERING_POTION, // potion and splash potion are in piglin bartering
				Items.ENDER_EYE,
				Items.END_PORTAL_FRAME,
				Items.ENDER_CHEST,
				Items.SKULL_BANNER_PATTERN
		);
	}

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
