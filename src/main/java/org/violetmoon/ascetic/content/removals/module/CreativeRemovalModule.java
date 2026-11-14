package org.violetmoon.ascetic.content.removals.module;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import javax.annotation.Nullable;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.client.event.play.ZClientTick;
import org.violetmoon.zeta.client.event.play.ZGatherTooltipComponents;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import com.google.common.collect.Sets;
import com.mojang.datafixers.util.Either;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.CreativeModeTabRegistry;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class CreativeRemovalModule extends ZetaModule {

	@Config public static boolean removeFromCreative = true;
	@Config public static boolean removeFromLootTables = true;
	@Config public static boolean showOnTooltip = true;
	
	@Config(description = "Allow other modules to use this module's functionality to hide/remove items that get cut by their changes.")
	public static boolean allowCrossModuleSignals = true;
	
	@Config(description = "For debugging purposes or if you need the item list for integration")
	public static boolean printRemovedItems = false;
	
	private static List<GuardedItemSet> moduleRemovals = new ArrayList<>();
	private static List<GuardedItemSet> moduleSafeguards = new ArrayList<>();

	private static Set<Item> removeFromCreativeItems = null;
	private static Set<Item> safeguardInCreativeItems = null;
	private static Set<Item> removedItems = null;
	
	private static boolean staticEnabled = false;
	private static boolean tabsDirty = false;
	
	public static TagKey<Item> creativeRemoveTag;
	public static TagKey<Item> creativeSafeguardTag;
	
	@LoadEvent
	public final void setup(ZCommonSetup event) {
		creativeRemoveTag = ItemTags.create(Ascetic.asResource("creative_remove"));
		creativeSafeguardTag = ItemTags.create(Ascetic.asResource("creative_safeguard"));
	}
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
		
		removeFromCreativeItems = new HashSet<>();
		safeguardInCreativeItems = new HashSet<>();
		
		if(allowCrossModuleSignals)
			processModuleRemovals();
	}
	
	@PlayEvent
	public void onTooltip(ZGatherTooltipComponents event) {
		if(!showOnTooltip)
			return;
		
		ItemStack stack = event.getItemStack();
		Item item = stack.getItem();
		
		if(removedItems.contains(item))
			event.getTooltipElements().add(1, Either.left(Component.translatable("ascetic.tooltip.removed").withStyle(ChatFormatting.RED)));
	}
	
	private static void processModuleRemovals() {
		for(GuardedItemSet mr : moduleRemovals)
			if(mr.guard().get())
				removeFromCreativeItems.addAll(mr.creativeItems());
		
		for(GuardedItemSet ms : moduleSafeguards)
			if(ms.guard.get())
				safeguardInCreativeItems.addAll(ms.creativeItems());
	}
	
	private static void addGuardedItemSet(ZetaModule source, @Nullable Supplier<Boolean> guard, List<GuardedItemSet> target, Item... creativeItems) {
		Supplier<Boolean> compositeGuard = source::isEnabled;
		if(guard != null)
			compositeGuard = () -> source.isEnabled() && guard.get();
		
		GuardedItemSet mr = new GuardedItemSet(compositeGuard, Sets.newHashSet(creativeItems));
		target.add(mr);	
	}
	
	public static void addModuleRemovals(ZetaModule source, @Nullable Supplier<Boolean> guard, Item... creativeItems) {
		addGuardedItemSet(source, guard, moduleRemovals, creativeItems);
	}
	
	public static void addModuleSafeguards(ZetaModule source, @Nullable Supplier<Boolean> guard, Item... creativeItems) {
		addGuardedItemSet(source, guard, moduleSafeguards, creativeItems);
	}
	
	@ZetaLoadModule(clientReplacement = true)
	public static class Client extends CreativeRemovalModule {
		
		@PlayEvent 
		public void loadComplete(ZClientTick.End event) {
			if(!tabsDirty)
				tabsDirty = updateCreativeTabs();
		}
		
		
		
		private final boolean updateCreativeTabs() {
			CreativeModeTab search = CreativeModeTabRegistry.getTab(ResourceLocation.withDefaultNamespace("search"));
			if(search == null || search.getDisplayItems().isEmpty())
				return false;
			
			removedItems = new HashSet<>();
			List<CreativeModeTab> tabs = CreativeModeTabRegistry.getSortedCreativeModeTabs();
			tabs.forEach(CreativeRemovalModule.Client::updateCreativeTab);
			
			updateCreativeTab(search);
			
			if(printRemovedItems) {
				Ascetic.LOGGER.info("====== BEGIN CREATIVE REMOVED ITEMS =====");
				removedItems.stream().map(Item::toString).forEach(Ascetic.LOGGER::info);
				Ascetic.LOGGER.info("====== END CREATIVE REMOVED ITEMS =====");
			}
			
			return true;
		}
		
		private static void updateCreativeTab(CreativeModeTab tab) {
			List<ItemStack> removals = tab.getDisplayItems().stream().filter(CreativeRemovalModule.Client::isFilteredStack).collect(Collectors.toList());
			tab.getDisplayItems().removeAll(removals);
			
			removals.stream().map(ItemStack::getItem).forEach(removedItems::add);
		}
		
		public static List<ItemStack> updateCreativeSearch(List<ItemStack> og) {
			if(!staticEnabled || !removeFromCreative)
				return og;
			
			og.removeIf(CreativeRemovalModule.Client::isFilteredStack);
			return og;
		}
		
		private static boolean isFilteredStack(ItemStack stack) {
			return stack != null && isRemoved(stack) && !isSafeguarded(stack);
		}
		
		private static boolean isRemoved(ItemStack stack) {
			return removeFromCreativeItems.contains(stack.getItem()) || stack.is(creativeRemoveTag);
		}
		
		private static boolean isSafeguarded(ItemStack stack) {
			return safeguardInCreativeItems.contains(stack.getItem()) || stack.is(creativeSafeguardTag);
		}
		
	}
	
	public static record GuardedItemSet(Supplier<Boolean> guard, Set<Item> creativeItems) {}
	
}
