package org.violetmoon.ascetic.content.revamps.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.horse.AbstractHorse;

@ZetaLoadModule(category = Ascetic.MODULE_REVAMPS)
public class HorseSimplificationModule extends ZetaModule {

	@Config public static double standardizedSpeed = 0.32;
	@Config public static double standardizedJumpHeight = 0.85;
	@Config public static int standardizedHealth = 20;
	
	private static boolean staticEnabled;
	
	@LoadEvent
	public void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
	}
	
	public static void setOffspringAttributes(AgeableMob parent, AbstractHorse child) {
		if(!staticEnabled)
			return;
		
		child.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(standardizedSpeed);
		child.getAttribute(Attributes.JUMP_STRENGTH).setBaseValue(standardizedJumpHeight);
		child.getAttribute(Attributes.MAX_HEALTH).setBaseValue(standardizedHealth);
	}

}
