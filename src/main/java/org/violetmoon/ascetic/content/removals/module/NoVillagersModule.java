package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.LootTableUtil;
import org.violetmoon.ascetic.base.util.OreRemover;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZAddReloadListener;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.event.play.entity.ZEntityJoinLevel;
import org.violetmoon.zeta.event.play.loading.ZLootTableLoad;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.worldgen.features.OreFeatures;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.horse.TraderLlama;
import net.minecraft.world.entity.monster.ZombieVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoVillagersModule extends ZetaModule {

	@Config public static boolean alsoDisableEmeralds = true;
	@Config public static boolean alsoDisableWanderingTrader = true;
	@Config public static String foxEmeraldReplacement = "minecraft:diamond";

	private static boolean staticEnabled;
	
	public NoVillagersModule() {
		CreativeRemovalModule.addModuleRemovals(this, null,
				Items.VILLAGER_SPAWN_EGG,
				Items.ZOMBIE_VILLAGER_SPAWN_EGG,
				Items.GLOBE_BANNER_PATTERN
		);
		
		CreativeRemovalModule.addModuleRemovals(this, () -> alsoDisableWanderingTrader,
				Items.WANDERING_TRADER_SPAWN_EGG,
				Items.TRADER_LLAMA_SPAWN_EGG
		);
		
		CreativeRemovalModule.addModuleRemovals(this, () -> alsoDisableEmeralds,
				Items.EMERALD,
				Items.EMERALD_BLOCK,
				Items.EMERALD_ORE,
				Items.DEEPSLATE_EMERALD_ORE
		);
	}
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
	}
	
	@PlayEvent
	public void onSpawn(ZEntityJoinLevel event) {
		Entity e = event.getEntity();
		if(e instanceof Villager || e instanceof ZombieVillager)
			event.cancel();
		
		else if(alsoDisableWanderingTrader && (e instanceof WanderingTrader || e instanceof TraderLlama))
			event.cancel();
	}
	
	@PlayEvent
	public final void onServerReload(ZAddReloadListener e) {
		if(!alsoDisableEmeralds)
			return;
		
		OreRemover.removeOre(e, OreFeatures.ORE_EMERALD);
	}
	
	@PlayEvent
	public void onLootTableLoad(ZLootTableLoad event) {
		if(alsoDisableEmeralds) {
			Holder<Item> emerald = Items.EMERALD.builtInRegistryHolder();
			Holder<Item> emeraldBlock = Items.EMERALD_BLOCK.builtInRegistryHolder();
			LootTableUtil.removeItemFromLootTable(event, (h) -> h.is(emerald) || h.is(emeraldBlock));
		}
	}
	
	public static ItemStack replaceFoxItem(ItemStack og) {
		if(!staticEnabled || !alsoDisableEmeralds || og.getItem() != Items.EMERALD)
			return og;
		
		Item item = BuiltInRegistries.ITEM.get(ResourceLocation.parse(foxEmeraldReplacement));
		if(item != Items.AIR)
			return new ItemStack(item);

		return og;
	}
	
}
