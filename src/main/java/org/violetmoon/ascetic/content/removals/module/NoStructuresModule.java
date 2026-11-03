package org.violetmoon.ascetic.content.removals.module;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.load.ZConfigChanged;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoStructuresModule extends ZetaModule {

	private static boolean staticEnabled;
	
	@Config public static boolean alsoDisableWells = true;
	@Config public static boolean alsoDisableMonsterRooms = true;
	
	public NoStructuresModule() {
		// TODO remove stuff from ItemRemovalModule
	}
	
	@LoadEvent
	public final void configChanged(ZConfigChanged event) {
		staticEnabled = isEnabled();
	}
	
	// from ChunkGeneratorMixin
	public static <T> void nix(CallbackInfoReturnable<T> cbi, T res) {
		if(staticEnabled) {
			cbi.setReturnValue(res);
			cbi.cancel();
		}
	}
	
	public static void nixWells(CallbackInfoReturnable<Boolean> cbi) {
		if(staticEnabled && alsoDisableWells)
			nix(cbi, false);
	}
	
	public static void nixMonsterRooms(CallbackInfoReturnable<Boolean> cbi) {
		if(staticEnabled && alsoDisableMonsterRooms)
			nix(cbi, false);
	}
	
}
