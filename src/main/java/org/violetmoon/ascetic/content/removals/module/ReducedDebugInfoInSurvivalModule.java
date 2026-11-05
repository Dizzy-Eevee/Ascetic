package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.client.event.play.ZClientTick;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class ReducedDebugInfoInSurvivalModule extends ZetaModule {

	@ZetaLoadModule(clientReplacement = true)
	public static class Client extends ReducedDebugInfoInSurvivalModule {
		
		@PlayEvent
		public void clientTick(ZClientTick.Start event) {
			Player player = Minecraft.getInstance().player;
			if(player == null)
				return;
			
			
			player.setReducedDebugInfo((!player.isCreative() && !player.isSpectator()) || player.level().getGameRules().getBoolean(GameRules.RULE_REDUCEDDEBUGINFO));
		}
		
	}
	
}
