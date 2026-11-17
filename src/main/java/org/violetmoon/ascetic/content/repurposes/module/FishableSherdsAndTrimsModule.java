package org.violetmoon.ascetic.content.repurposes.module;

import java.util.ArrayList;
import java.util.List;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.LootTableUtil;
import org.violetmoon.ascetic.content.repurposes.gen.LootTagResolverCondition;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.event.play.loading.ZLootTableLoad;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class FishableSherdsAndTrimsModule extends ZetaModule {

	@Config public static int trimWeight = 1;
	@Config public static int trimQuality = 0;
	
	@LoadEvent
	public void register(ZRegister event) {
		event.getRegistry().register(new LootItemConditionType(LootTagResolverCondition.CODEC), "loot_tag_resolver", Registries.LOOT_CONDITION_TYPE);
	}
	
	@PlayEvent
	public void onLootTableLoad(ZLootTableLoad event) {
		if(!event.getName().equals(BuiltInLootTables.FISHING_TREASURE.location()))
			return;
		
		addItem(event, BiomeTags.IS_OCEAN, trimWeight, trimQuality, Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE);
	}
	
	private void addItem(ZLootTableLoad event, TagKey<Biome> biomes, int weight, int quality, Item... items) {
		LootItemCondition.Builder conditionBuilder = new LootTagResolverCondition.Builder(biomes);
		List<LootPoolEntryContainer> additions = new ArrayList<>(items.length);

		for(Item i : items) 
			additions.add(LootItem.lootTableItem(i)
					.setWeight(weight)
					.setQuality(quality)
					.when(conditionBuilder)
					.build());
		
		LootTableUtil.addMultipleItemsToLootTable(event, additions);
	}

}
