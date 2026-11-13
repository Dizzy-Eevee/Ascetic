package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.event.play.entity.living.ZLivingDrops;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoNetherModule extends ZetaModule {

	@Config public static String portalReplaceBlock = "minecraft:netherrack";
	@Config public static boolean replaceGlowstoneDropsWithGlowBerries = true;
	
	private static boolean staticEnabled;
	private static BlockState portalReplaceBlockState;

	public NoNetherModule() {
		CreativeRemovalModule.addModuleRemovals(this, null, 
				Items.PIGLIN_HEAD,
				Items.PIGLIN_SPAWN_EGG,
				Items.ZOMBIFIED_PIGLIN_SPAWN_EGG,
				Items.SOUL_SAND,
				Items.SOUL_SOIL,
				Items.GHAST_TEAR,
				Items.GHAST_SPAWN_EGG,
				Items.MAGMA_CREAM,
				Items.MAGMA_CUBE_SPAWN_EGG,
				Items.ANCIENT_DEBRIS,
				Items.NETHERITE_SCRAP,
				Items.NETHERITE_INGOT,
				Items.NETHER_GOLD_ORE,
				Items.SHROOMLIGHT,
				Items.TWISTING_VINES,
				Items.WEEPING_VINES,
				Items.NETHER_SPROUTS,
				Items.SOUL_CAMPFIRE,
				Items.HOGLIN_SPAWN_EGG,
				Items.ZOGLIN_SPAWN_EGG,
				Items.STRIDER_SPAWN_EGG,
				Items.LODESTONE,
				
				Items.NETHER_WART_BLOCK,
				Items.CRIMSON_BUTTON,
				Items.CRIMSON_DOOR,
				Items.CRIMSON_FENCE,
				Items.CRIMSON_FENCE_GATE,
				Items.CRIMSON_FUNGUS,
				Items.CRIMSON_HANGING_SIGN,
				Items.CRIMSON_HYPHAE,
				Items.CRIMSON_NYLIUM,
				Items.CRIMSON_PLANKS,
				Items.CRIMSON_PRESSURE_PLATE,
				Items.CRIMSON_ROOTS,
				Items.CRIMSON_SIGN,
				Items.CRIMSON_SLAB,
				Items.CRIMSON_STAIRS,
				Items.CRIMSON_STEM,
				Items.CRIMSON_TRAPDOOR,
				Items.STRIPPED_CRIMSON_HYPHAE,
				Items.STRIPPED_CRIMSON_STEM,
				
				Items.WARPED_WART_BLOCK,
				Items.WARPED_BUTTON,
				Items.WARPED_DOOR,
				Items.WARPED_FENCE,
				Items.WARPED_FENCE_GATE,
				Items.WARPED_FUNGUS,
				Items.WARPED_FUNGUS_ON_A_STICK,
				Items.WARPED_HANGING_SIGN,
				Items.WARPED_HYPHAE,
				Items.WARPED_NYLIUM,
				Items.WARPED_PLANKS,
				Items.WARPED_PRESSURE_PLATE,
				Items.WARPED_ROOTS,
				Items.WARPED_SIGN,
				Items.WARPED_SLAB,
				Items.WARPED_STAIRS,
				Items.WARPED_STEM,
				Items.WARPED_TRAPDOOR,
				Items.STRIPPED_WARPED_HYPHAE,
				Items.STRIPPED_WARPED_STEM,
				
				Items.BASALT,
				Items.POLISHED_BASALT,
				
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
				Items.NETHER_QUARTZ_ORE,
				Items.SMOOTH_QUARTZ,
				Items.SMOOTH_QUARTZ_SLAB,
				Items.SMOOTH_QUARTZ_STAIRS
		);
		
		CreativeRemovalModule.addModuleRemovals(this, () -> replaceGlowstoneDropsWithGlowBerries,
				Items.GLOWSTONE,
				Items.GLOWSTONE_DUST,
				Items.REDSTONE_LAMP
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
				Items.PIGLIN_BRUTE_SPAWN_EGG,
				
				// Craftable AND on Ancient Cities
				Items.SOUL_LANTERN,
				Items.SOUL_TORCH,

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
				Items.NETHERITE_BLOCK,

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
				Items.SPLASH_POTION, // normal potion isn't removed because water bottle is a potion item thanks mojang
				Items.LINGERING_POTION,
				Items.ENDER_EYE,
				Items.END_PORTAL_FRAME,
				Items.ENDER_CHEST,
				Items.SKULL_BANNER_PATTERN,
				Items.RED_NETHER_BRICK_SLAB,
				Items.RED_NETHER_BRICK_STAIRS,
				Items.RED_NETHER_BRICK_WALL,
				Items.RED_NETHER_BRICKS,
				
				// Ruined Portal
				Items.FIRE_CHARGE,
				Items.CRYING_OBSIDIAN,
				Items.RESPAWN_ANCHOR,
				Items.BLACKSTONE,
				Items.BLACKSTONE_SLAB,
				Items.BLACKSTONE_STAIRS,
				Items.BLACKSTONE_WALL,
				Items.CHISELED_POLISHED_BLACKSTONE,
				Items.CRACKED_POLISHED_BLACKSTONE_BRICKS,
				Items.POLISHED_BLACKSTONE,
				Items.POLISHED_BLACKSTONE_BRICK_SLAB,
				Items.POLISHED_BLACKSTONE_BRICK_STAIRS,
				Items.POLISHED_BLACKSTONE_BRICK_WALL,
				Items.POLISHED_BLACKSTONE_BRICKS,
				Items.POLISHED_BLACKSTONE_BUTTON,
				Items.POLISHED_BLACKSTONE_PRESSURE_PLATE,
				Items.POLISHED_BLACKSTONE_SLAB,
				Items.POLISHED_BLACKSTONE_STAIRS,
				Items.POLISHED_BLACKSTONE_WALL
		);
		
		CreativeRemovalModule.addModuleRemovals(module, () -> !portalReplaceBlock.equals("minecraft:netherrack"),
				Items.NETHERRACK,
				Items.NETHER_BRICK,
				Items.NETHER_BRICK_FENCE,
				Items.NETHER_BRICK_SLAB,
				Items.NETHER_BRICK_STAIRS,
				Items.NETHER_BRICK_WALL,
				Items.NETHER_BRICKS,
				Items.CHISELED_NETHER_BRICKS,
				Items.CRACKED_NETHER_BRICKS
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

	@PlayEvent
	public void onDrops(ZLivingDrops event) {
		if(!replaceGlowstoneDropsWithGlowBerries)
			return;
		
		for(ItemEntity i : event.getDrops())
			if(i.getItem().getItem() == Items.GLOWSTONE_DUST)
				i.setItem(new ItemStack(Items.GLOW_BERRIES, i.getItem().getCount()));
	}
	
	public static BlockState getPortalBlockState(BlockState og) {
		if(!staticEnabled)
			return og;
		return portalReplaceBlockState;
	}

}
