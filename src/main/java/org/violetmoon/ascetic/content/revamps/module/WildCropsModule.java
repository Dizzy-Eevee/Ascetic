package org.violetmoon.ascetic.content.revamps.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.content.repurposes.block.WildCropBlock;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

@ZetaLoadModule(category = Ascetic.MODULE_REVAMPS)
public class WildCropsModule extends ZetaModule {

	// TODO impl random textures for these
	
	public static WildCropBlock wildCarrot;
	public static WildCropBlock wildPotato;
	
	@LoadEvent
	public void register(ZRegister event) {
        wildCarrot = new WildCropBlock("wild_carrot", this);
        wildPotato = new WildCropBlock("wild_potato", this);
	}
	
}
