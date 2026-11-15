package org.violetmoon.ascetic.content.removals.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.LootTableUtil;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.play.entity.ZEntityJoinLevel;
import org.violetmoon.zeta.event.play.loading.ZLootTableLoad;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;

@ZetaLoadModule(category = Ascetic.MODULE_REMOVALS)
public class NoPhantomsModule extends ZetaModule {

	public NoPhantomsModule() {
		CreativeRemovalModule.addModuleRemovals(this, null,
				Items.PHANTOM_MEMBRANE,
				Items.PHANTOM_SPAWN_EGG
		);
	}
	
	@PlayEvent
	public void onSpawn(ZEntityJoinLevel event) {
		Entity e = event.getEntity();
		if(e instanceof Phantom)
			event.cancel();
	}
	
	@PlayEvent
	public void onLootTableLoad(ZLootTableLoad event) {
		if(event.getName().equals(BuiltInLootTables.CAT_MORNING_GIFT.location()))
			LootTableUtil.removeItemFromLootTable(event, Items.PHANTOM_MEMBRANE);
	}
	
}
