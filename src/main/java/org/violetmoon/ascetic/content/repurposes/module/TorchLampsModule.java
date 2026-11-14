package org.violetmoon.ascetic.content.repurposes.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.world.item.Items;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class TorchLampsModule extends ZetaModule {

	public TorchLampsModule() {
		CreativeRemovalModule.addModuleSafeguards(this, null, 
				Items.REDSTONE_LAMP,
				
				Items.COPPER_BULB,
				Items.EXPOSED_COPPER_BULB,
				Items.OXIDIZED_COPPER_BULB,
				Items.WAXED_COPPER_BULB,
				Items.WAXED_EXPOSED_COPPER_BULB,
				Items.WAXED_OXIDIZED_COPPER_BULB,
				Items.WAXED_WEATHERED_COPPER_BULB,
				Items.WEATHERED_COPPER_BULB
		);
	}
	
}
