package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.event.play.entity.living.ZLivingDrops;
import org.violetmoon.zeta.item.ZetaItem;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class BurntMeatModule extends ZetaModule {
	
	public static ZetaItem burntMeat;
	
	public static TagKey<Item> burnableMeatTag;

	@LoadEvent
	public final void setup(ZCommonSetup event) {
		burnableMeatTag = ItemTags.create(Ascetic.asResource("burnable_meat"));
	}
	
	@LoadEvent
	public void register(ZRegister event) {
		burntMeat = new ZetaItem("burnt_meat", this, new Item.Properties().food(new FoodProperties.Builder()
		        .nutrition(2)
		        .saturationModifier(0.1F)
		        .effect(new MobEffectInstance(MobEffects.HUNGER, 200, 0), 1F)
		        .build()));
		burntMeat.setCreativeTab(CreativeModeTabs.FOOD_AND_DRINKS, Items.COOKED_CHICKEN, false);
	}
	
	@PlayEvent
	public void onDrops(ZLivingDrops event) {
		if(event.getEntity() instanceof Player || !event.getEntity().isOnFire())
			return;
		
		event.getDrops().forEach(e -> {
			ItemStack stack = e.getItem();
			if(stack.is(burnableMeatTag))
				e.setItem(new ItemStack(burntMeat, stack.getCount()));
		});
	}

}
