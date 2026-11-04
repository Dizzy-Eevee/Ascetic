package org.violetmoon.ascetic.content.removals.module;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import javax.annotation.Nullable;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.event.play.entity.player.ZPlayerTick;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import com.google.common.collect.Lists;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.CreativeModeTabRegistry;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class CreativeRemovalModule extends ZetaModule {

	@Config public static boolean removeFromCreative = true;
	@Config public static boolean removeFromLootTables = true;
	
	@Config(description = "Allow other modules to use this module's functionality to hide/remove items that get cut by their changes.")
	public static boolean allowCrossModuleSignals = true;
	
	@Config(description = "Set this to an item tag resource location to have the items in that tag be hidden from creative. Not set by default and must be provided by a data pack.")
	public static String creativeRemoveTag = "";

	@Config(description = "Set this to an item tag resource location to have the items in that tag be removed from loot tables. Not set by default and must be provided by a data pack.")
	public static String lootTableRemoveTag = "";
	
	private static List<GuardedItemSet> moduleRemovals = new ArrayList<>();
	private static List<GuardedItemSet> moduleSafeguards = new ArrayList<>();

	private static List<Item> removeFromCreativeItems = null;
	
	private static boolean staticEnabled = false;
	private static boolean tabsDirty = false;
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
		// TODO allow safeguarding and removing from tags
		
		removeFromCreativeItems = new ArrayList<>();
		
		if(allowCrossModuleSignals)
			processModuleRemovals();
	}
	
	@PlayEvent
	public void loadComplete(ZPlayerTick.End event) {
		if(!tabsDirty)
			tabsDirty = updateCreativeTabs();
	}
	
	public static List<ItemStack> updateCreativeSearch(List<ItemStack> og) {
		if(!staticEnabled || !removeFromCreative)
			return og;
		
		og.removeIf(CreativeRemovalModule::isFilteredStack);
		return og;
	}
	
	private final boolean updateCreativeTabs() {
		CreativeModeTab search = CreativeModeTabRegistry.getTab(ResourceLocation.withDefaultNamespace("search"));
		if(search == null || search.getDisplayItems().isEmpty())
			return false;
		
		List<CreativeModeTab> tabs = CreativeModeTabRegistry.getSortedCreativeModeTabs();
		tabs.forEach(CreativeRemovalModule::updateCreativeTab);
		
		updateCreativeTab(search);
		
		return true;
	}
	
	private static void updateCreativeTab(CreativeModeTab tab) {
		tab.getDisplayItems().removeIf(CreativeRemovalModule::isFilteredStack);
	}
	
	private static boolean isFilteredStack(ItemStack stack) {
		return stack != null && removeFromCreativeItems.contains(stack.getItem());
	}
	
	private static void processModuleRemovals() {
		for(GuardedItemSet mr : moduleRemovals)
			if(mr.guard().get())
				removeFromCreativeItems.addAll(mr.creativeItems());
		
		for(GuardedItemSet ms : moduleSafeguards)
			if(ms.guard.get())
				removeFromCreativeItems.removeAll(ms.creativeItems());
	}
	
	private static void addGuardedItemSet(ZetaModule source, @Nullable Supplier<Boolean> guard, List<GuardedItemSet> target, Item... creativeItems) {
		Supplier<Boolean> compositeGuard = source::isEnabled;
		if(guard != null)
			compositeGuard = () -> source.isEnabled() && guard.get();
		
		GuardedItemSet mr = new GuardedItemSet(compositeGuard, Lists.newArrayList(creativeItems));
		target.add(mr);	
	}
	
	public static void addModuleRemovals(ZetaModule source, @Nullable Supplier<Boolean> guard, Item... creativeItems) {
		addGuardedItemSet(source, guard, moduleRemovals, creativeItems);
	}
	
	public static void addModuleSafeguards(ZetaModule source, @Nullable Supplier<Boolean> guard, Item... creativeItems) {
		addGuardedItemSet(source, guard, moduleSafeguards, creativeItems);
	}
	
	public static record GuardedItemSet(Supplier<Boolean> guard, List<Item> creativeItems) {}
	
}
