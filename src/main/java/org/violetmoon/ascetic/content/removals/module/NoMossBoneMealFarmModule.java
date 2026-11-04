package org.violetmoon.ascetic.content.removals.module;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoMossBoneMealFarmModule extends ZetaModule {

	private static boolean staticEnabled;
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
	}
	
	public static void nix(ItemStack itemstack, CallbackInfoReturnable<Float> cbi) {
		if(!staticEnabled)
			return;
		
		Item item = itemstack.getItem();
		if(item == Items.AZALEA || item == Items.FLOWERING_AZALEA || item == Items.MOSS_BLOCK || item == Items.MOSS_CARPET) {
			cbi.setReturnValue(0.0F);
			cbi.cancel();
		}
	
	}
	
}
