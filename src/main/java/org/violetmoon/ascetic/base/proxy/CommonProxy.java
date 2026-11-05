package org.violetmoon.ascetic.base.proxy;

import java.util.List;

import net.minecraft.world.item.Items;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.config.AsceticGeneralConfig;
import org.violetmoon.zeta.module.ZetaCategory;
import org.violetmoon.zetaimplforge.module.ModFileScanDataModuleFinder;

public class CommonProxy {

    public void start() {
        Ascetic.ZETA.loadModules(
                List.of(
                        new ZetaCategory(Ascetic.MODULE_REMOVALS, Items.BARRIER),
                        new ZetaCategory(Ascetic.MODULE_REVAMPS, Items.ARROW),
                        new ZetaCategory(Ascetic.MODULE_REPURPOSES, Items.PRISMARINE_SHARD)
                ),
                new ModFileScanDataModuleFinder(Ascetic.MOD_ID), //forge only
                AsceticGeneralConfig.INSTANCE
        );
    }

}
