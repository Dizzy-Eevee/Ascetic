package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.play.ZLevelTick;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameRules.BooleanValue;
import net.minecraft.world.level.Level;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoPatrolsModule extends ZetaModule {

	@PlayEvent
	public void levelTick(ZLevelTick.Start event) {
		Level level = event.getLevel();
		if(!level.isClientSide) {
			BooleanValue rule = level.getGameRules().getRule(GameRules.RULE_DO_PATROL_SPAWNING);
			if(rule.get())
				rule.set(false, level.getServer());
		}
	}
	
}
