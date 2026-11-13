package org.violetmoon.ascetic.content.repurposes.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.content.removals.module.CreativeRemovalModule;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.world.item.Items;

@ZetaLoadModule(category = Ascetic.MODULE_REPURPOSES)
public class CraftableHorseArmorModule extends ZetaModule {

	public CraftableHorseArmorModule() {
		CreativeRemovalModule.addModuleSafeguards(this, null, 
				Items.IRON_HORSE_ARMOR,
				Items.GOLDEN_HORSE_ARMOR,
				Items.DIAMOND_HORSE_ARMOR
		);
	}
	
}
