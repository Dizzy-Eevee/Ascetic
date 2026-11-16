package org.violetmoon.ascetic.content.removals.module;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.LootTableUtil;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.event.play.entity.living.ZLivingDrops;
import org.violetmoon.zeta.event.play.entity.player.ZPlayerInteract;
import org.violetmoon.zeta.event.play.loading.ZLootTableLoad;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoStructuresModule extends ZetaModule {

	private static boolean staticEnabled;
	
	@Config public static boolean alsoDisableWells = true;
	@Config public static boolean alsoDisableMonsterRooms = true;
	@Config public static boolean preventPotionDropping = true;
	@Config public static boolean removeNautilusShellFromFishing = true;
	@Config public static boolean preventOpeningSmithingTable = false;
	
	public NoStructuresModule() {
		CreativeRemovalModule.addModuleRemovals(this, null,
				// End Dimension Items
				Items.END_STONE,
				Items.END_STONE_BRICKS,
				Items.END_STONE_BRICK_STAIRS,
				Items.END_STONE_BRICK_SLAB,
				Items.END_STONE_BRICK_WALL,
				Items.PURPUR_BLOCK,
				Items.PURPUR_PILLAR,
				Items.PURPUR_STAIRS,
				Items.PURPUR_SLAB,
				Items.END_CRYSTAL,
				Items.SHULKER_SHELL,
				Items.SHULKER_SPAWN_EGG,
				Items.SHULKER_BOX,
				Items.BLACK_SHULKER_BOX,
				Items.BLUE_SHULKER_BOX,
				Items.BROWN_SHULKER_BOX,
				Items.CYAN_SHULKER_BOX,
				Items.GRAY_SHULKER_BOX,
				Items.GREEN_SHULKER_BOX,
				Items.LIGHT_BLUE_SHULKER_BOX,
				Items.LIGHT_GRAY_SHULKER_BOX,
				Items.LIME_SHULKER_BOX,
				Items.MAGENTA_SHULKER_BOX,
				Items.ORANGE_SHULKER_BOX,
				Items.PINK_SHULKER_BOX,
				Items.PURPLE_SHULKER_BOX,
				Items.RED_SHULKER_BOX,
				Items.YELLOW_SHULKER_BOX,
				Items.WHITE_SHULKER_BOX,
				Items.END_ROD,
				Items.DRAGON_BREATH,
				Items.DRAGON_EGG,
				Items.DRAGON_HEAD,
				Items.ENDER_DRAGON_SPAWN_EGG,
				Items.ELYTRA,
				Items.CHORUS_FLOWER,
				Items.CHORUS_FRUIT,
				Items.CHORUS_PLANT,
				Items.POPPED_CHORUS_FRUIT,
				
				// Ocean Monument Items
				Items.SEA_LANTERN,
				Items.PRISMARINE,
				Items.PRISMARINE_BRICK_SLAB,
				Items.PRISMARINE_BRICK_STAIRS,
				Items.PRISMARINE_BRICKS,
				Items.PRISMARINE_CRYSTALS,
				Items.PRISMARINE_SHARD,
				Items.PRISMARINE_SLAB,
				Items.PRISMARINE_STAIRS,
				Items.PRISMARINE_WALL,
				Items.DARK_PRISMARINE,
				Items.DARK_PRISMARINE_SLAB,
				Items.DARK_PRISMARINE_STAIRS,
				Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SPONGE,
				Items.WET_SPONGE,
				Items.GUARDIAN_SPAWN_EGG,
				Items.ELDER_GUARDIAN_SPAWN_EGG,
				
				// Archaeology Items
				Items.SUSPICIOUS_SAND,
				Items.SUSPICIOUS_GRAVEL,
				Items.SNIFFER_EGG,
				Items.SNIFFER_SPAWN_EGG,
				Items.TORCHFLOWER,
				Items.TORCHFLOWER_SEEDS,
				Items.PITCHER_PLANT,
				Items.PITCHER_POD,
				
				// Pottery Sherds
				Items.ARCHER_POTTERY_SHERD,
				Items.MINER_POTTERY_SHERD,
				Items.PRIZE_POTTERY_SHERD,
				Items.SKULL_POTTERY_SHERD,
				Items.ARMS_UP_POTTERY_SHERD,
				Items.BREWER_POTTERY_SHERD,
				Items.ANGLER_POTTERY_SHERD,
				Items.SHELTER_POTTERY_SHERD,
				Items.SNORT_POTTERY_SHERD,
				Items.BLADE_POTTERY_SHERD,
				Items.EXPLORER_POTTERY_SHERD,
				Items.MOURNER_POTTERY_SHERD,
				Items.PLENTY_POTTERY_SHERD,
				Items.BURN_POTTERY_SHERD,
				Items.DANGER_POTTERY_SHERD,
				Items.FRIEND_POTTERY_SHERD,
				Items.HEART_POTTERY_SHERD,
				Items.HEARTBREAK_POTTERY_SHERD,
				Items.HOWL_POTTERY_SHERD,
				Items.SHEAF_POTTERY_SHERD,
				Items.SCRAPE_POTTERY_SHERD,
				Items.FLOW_POTTERY_SHERD,
				Items.GUSTER_POTTERY_SHERD,
				
				// Armor Trims
				Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE,
				
				// Trial Chamber
				Items.VAULT,
				Items.BREEZE_ROD,
				Items.BREEZE_SPAWN_EGG,
				Items.WIND_CHARGE,
				Items.MUSIC_DISC_RELIC,
				Items.MUSIC_DISC_PRECIPICE,
				Items.MUSIC_DISC_CREATOR,
				Items.MUSIC_DISC_CREATOR_MUSIC_BOX,
				Items.MACE,
				Items.HEAVY_CORE,
				Items.FLOW_BANNER_PATTERN,
				Items.GUSTER_BANNER_PATTERN,
				Items.OMINOUS_TRIAL_KEY,
				Items.TRIAL_KEY,
				Items.TRIAL_SPAWNER,
				
				// Copper Bulks (combo of Trial Chamber for natural spawn + Nether Fortress)
				Items.COPPER_BULB,
				Items.EXPOSED_COPPER_BULB,
				Items.OXIDIZED_COPPER_BULB,
				Items.WAXED_COPPER_BULB,
				Items.WAXED_EXPOSED_COPPER_BULB,
				Items.WAXED_OXIDIZED_COPPER_BULB,
				Items.WAXED_WEATHERED_COPPER_BULB,
				Items.WEATHERED_COPPER_BULB,
				
				// Ancient City
				Items.RECOVERY_COMPASS,
				Items.MUSIC_DISC_5,
				Items.ECHO_SHARD,
				Items.DISC_FRAGMENT_5,
				Items.REINFORCED_DEEPSLATE,
				Items.WARDEN_SPAWN_EGG,
				
				// Other Structures
				Items.HEART_OF_THE_SEA,
				Items.CONDUIT,
				Items.MUSIC_DISC_OTHERSIDE,
				Items.SPAWNER,
				Items.ENCHANTED_GOLDEN_APPLE,
				Items.IRON_HORSE_ARMOR,
				Items.GOLDEN_HORSE_ARMOR,
				Items.DIAMOND_HORSE_ARMOR,
				Items.TOTEM_OF_UNDYING,
				Items.MOJANG_BANNER_PATTERN,
				Items.CAVE_SPIDER_SPAWN_EGG
		);
		
		NoNetherModule.removeNetherStructureItems(this);
		
		CreativeRemovalModule.addModuleRemovals(this, () -> Ascetic.ZETA.modules.isEnabled(NoVillagersModule.class),
				Items.BELL,
				Items.EXPERIENCE_BOTTLE,
				Items.TIPPED_ARROW,
				Items.RAVAGER_SPAWN_EGG,
				Items.EVOKER_SPAWN_EGG,
				Items.ALLAY_SPAWN_EGG,
				Items.VINDICATOR_SPAWN_EGG,
				Items.VEX_SPAWN_EGG,
				Items.BEETROOT,
				Items.BEETROOT_SEEDS,
				Items.BEETROOT_SOUP,
				Items.CAT_SPAWN_EGG
		);
		
		CreativeRemovalModule.addModuleRemovals(this, () -> Ascetic.ZETA.modules.isEnabled(NoPatrolsModule.class),
				Items.OMINOUS_BOTTLE,
				Items.PILLAGER_SPAWN_EGG
		);
		
		CreativeRemovalModule.addModuleRemovals(this, () -> removeNautilusShellFromFishing),
				Items.NAUTILUS_SHELL
		);
	}
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
	}
	
	@PlayEvent
	public void onLootTableLoad(ZLootTableLoad event) {
		if(removeNautilusShellFromFishing && event.getName().equals(BuiltInLootTables.FISHING_TREASURE.location()))
			LootTableUtil.removeItemFromLootTable(event, Items.NAUTILUS_SHELL);
		
		if(preventPotionDropping)
			LootTableUtil.removeItemFromLootTable(event, Items.TIPPED_ARROW);
	}
	
	@PlayEvent
	public void onDrops(ZLivingDrops event) {
		if(event.getEntity() instanceof Player || !preventPotionDropping)
			return; // don't mess with potions players might get some other way
		
		event.getDrops().removeIf(e -> {
			ItemStack s = e.getItem();
			if(s.getItem() != Items.POTION)
				return false;
			
			PotionContents potion = s.getComponents().getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
			return !potion.is(Potions.WATER);
		});
	}
	
	@PlayEvent
	public void onUse(ZPlayerInteract.RightClickBlock event) {
		if(preventOpeningSmithingTable && event.getLevel().getBlockState(event.getPos()).is(Blocks.SMITHING_TABLE)) {
			event.setCancellationResult(InteractionResult.PASS);
			event.cancel();	
		}
	}
	
	// from ChunkGeneratorMixin
	public static <T> void nix(CallbackInfoReturnable<T> cbi, T res) {
		if(staticEnabled) {
			cbi.setReturnValue(res);
			cbi.cancel();
		}
	}
	
	public static void nixWells(CallbackInfoReturnable<Boolean> cbi) {
		if(staticEnabled && alsoDisableWells)
			nix(cbi, false);
	}
	
	public static void nixMonsterRooms(CallbackInfoReturnable<Boolean> cbi) {
		if(staticEnabled && alsoDisableMonsterRooms)
			nix(cbi, false);
	}
	
	public static void nixCreativePotions(CreativeModeTab.Output output, HolderLookup<Potion> potions, Item item, CreativeModeTab.TabVisibility tabVisibility, FeatureFlagSet requiredFeatures, CallbackInfo cbi) {
		if(staticEnabled) {
			output.accept(PotionContents.createItemStack(item, Potions.WATER));
			cbi.cancel();
		}
	}
	
}
