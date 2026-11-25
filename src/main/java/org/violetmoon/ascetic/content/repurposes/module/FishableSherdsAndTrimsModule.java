package org.violetmoon.ascetic.content.repurposes.module;

import java.util.ArrayList;
import java.util.List;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.LootTableUtil;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;
import org.violetmoon.ascetic.content.repurposes.gen.LootTagResolverCondition;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.event.play.loading.ZLootTableLoad;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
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

	@Config public static int sherdWeight = 1;
	@Config public static int sherdQuality = 0;
	
	@Config(flag = "fishable_trims")
	public static boolean enableTrims = true;
	
	@Config(flag = "fishable_sherds") 
	public static boolean enableSherds = true;
	
	@Config(description = "Additional trims to be made fishable. Format is namespace:id=name (eg. mymod:my_trim=my).\n"
			+ "Make a tag in /data/ascetic/worldgen/biome/fishing/trims/name.json (eg my.json) to hold the biomes for each.")
	public static List<String> extraTrims = new ArrayList<>();

	@Config(description = "Additional sherds to be made fishable. Format is namespace:id=name (eg. mymod:my_sherd=my).\n"
			+ "Make a tag in /data/ascetic/tags/worldgen/biome/fishing/sherds/name.json (eg my.json) to hold the biomes for each.")
	public static List<String> extraSherds = new ArrayList<>();
	
	private static List<FishableEntry> fishableEntries = List.of();

	public FishableSherdsAndTrimsModule() {
		CreativeRemovalModule.addModuleSafeguards(this, () -> enableTrims,
				Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE,
				Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE
		);
	
		CreativeRemovalModule.addModuleSafeguards(this, () -> enableSherds,
				Items.ARCHER_POTTERY_SHERD,
				Items.MINER_POTTERY_SHERD,
				Items.PRIZE_POTTERY_SHERD,
				Items.SKULL_POTTERY_SHERD,
				Items.ARMS_UP_POTTERY_SHERD,
				Items.BREWER_POTTERY_SHERD,
				Items.GUSTER_POTTERY_SHERD,
				Items.ANGLER_POTTERY_SHERD,
				Items.SHELTER_POTTERY_SHERD,
				Items.SNORT_POTTERY_SHERD,
				Items.BLADE_POTTERY_SHERD,
				Items.EXPLORER_POTTERY_SHERD,
				Items.MOURNER_POTTERY_SHERD,
				Items.PLENTY_POTTERY_SHERD,
				Items.FLOW_POTTERY_SHERD,
				Items.BURN_POTTERY_SHERD,
				Items.DANGER_POTTERY_SHERD,
				Items.FRIEND_POTTERY_SHERD,
				Items.HEART_POTTERY_SHERD,
				Items.HEARTBREAK_POTTERY_SHERD,
				Items.HOWL_POTTERY_SHERD,
				Items.SHEAF_POTTERY_SHERD,
				Items.SCRAPE_POTTERY_SHERD
			);
	}

	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		List<FishableEntry> entries = new ArrayList<>();

		addTrim(entries, "tide", Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "sentry", Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "vex", Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "wild", Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "coast", Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "dune", Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "ward", Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "silence", Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "snout", Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "rib", Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "flow", Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "bolt", Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "wayfinder", Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "raiser", Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "shaper", Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE);
		addTrim(entries, "host", Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE);
		
		addCustoms(entries, extraTrims, this::addTrim);
		
		addSherd(entries, "archer", Items.ARCHER_POTTERY_SHERD);
		addSherd(entries, "miner", Items.MINER_POTTERY_SHERD);
		addSherd(entries, "prize", Items.PRIZE_POTTERY_SHERD);
		addSherd(entries, "skull", Items.SKULL_POTTERY_SHERD);
		addSherd(entries, "arms_up", Items.ARMS_UP_POTTERY_SHERD);
		addSherd(entries, "brewer", Items.BREWER_POTTERY_SHERD);
		addSherd(entries, "guster", Items.GUSTER_POTTERY_SHERD);
		addSherd(entries, "angler", Items.ANGLER_POTTERY_SHERD);
		addSherd(entries, "shelter", Items.SHELTER_POTTERY_SHERD);
		addSherd(entries, "snort", Items.SNORT_POTTERY_SHERD);
		addSherd(entries, "blade", Items.BLADE_POTTERY_SHERD);
		addSherd(entries, "explorer", Items.EXPLORER_POTTERY_SHERD);
		addSherd(entries, "mourner", Items.MOURNER_POTTERY_SHERD);
		addSherd(entries, "plenty", Items.PLENTY_POTTERY_SHERD);
		addSherd(entries, "flow", Items.FLOW_POTTERY_SHERD);
		addSherd(entries, "burn", Items.BURN_POTTERY_SHERD);
		addSherd(entries, "danger", Items.DANGER_POTTERY_SHERD);
		addSherd(entries, "friend", Items.FRIEND_POTTERY_SHERD);
		addSherd(entries, "heart", Items.HEART_POTTERY_SHERD);
		addSherd(entries, "heartbreak", Items.HEARTBREAK_POTTERY_SHERD);
		addSherd(entries, "howl", Items.HOWL_POTTERY_SHERD);
		addSherd(entries, "sheaf", Items.SHEAF_POTTERY_SHERD);
		addSherd(entries, "scrape", Items.SCRAPE_POTTERY_SHERD);
		
		addCustoms(entries, extraSherds, this::addSherd);

		fishableEntries = entries;
	}

	@LoadEvent
	public void register(ZRegister event) {
		event.getRegistry().register(new LootItemConditionType(LootTagResolverCondition.CODEC), "loot_tag_resolver", Registries.LOOT_CONDITION_TYPE);
	}

	@PlayEvent
	public void onLootTableLoad(ZLootTableLoad event) {
		if(!event.getName().equals(BuiltInLootTables.FISHING_TREASURE.location()))
			return;

		for(FishableEntry entry : fishableEntries)
			if(entry.isTrim()) {
				if(enableTrims)
					addItem(event, entry.biomes(), trimWeight, trimQuality, entry.item());
			} else {
				if(enableSherds)
					addItem(event, entry.biomes(), sherdWeight, sherdQuality, entry.item());
			}
	}
	
	private void addCustoms(List<FishableEntry> entries, List<String> customs, ListAdder adder) {
		for(String s : customs) {
			String[] toks = s.split("=");
			if(toks.length != 2)
				continue;
			
			Item item = BuiltInRegistries.ITEM.get(ResourceLocation.parse(toks[0]));
			if(item == Items.AIR)
				continue;
			
			adder.add(entries, toks[1], item);
		}
	}

	private void addTrim(List<FishableEntry> entries, String tag, Item item) {
		entries.add(new FishableEntry(forTrimTag(tag), true, item));
	}

	private void addSherd(List<FishableEntry> entries, String tag, Item item) {
		entries.add(new FishableEntry(forSherdTag(tag), false, item));
	}

	private TagKey<Biome> forTrimTag(String s) {
		return TagKey.create(Registries.BIOME, Ascetic.asResource("fishing/trims/" + s));
	}

	private TagKey<Biome> forSherdTag(String s) {
		return TagKey.create(Registries.BIOME, Ascetic.asResource("fishing/sherds/" + s));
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

	private static record FishableEntry(TagKey<Biome> biomes, boolean isTrim, Item item) { }
	private static interface ListAdder { void add(List<FishableEntry> entries, String tag, Item item); }

}
