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
                        new ZetaCategory("test", Items.BARRIER)
                ),
                new ModFileScanDataModuleFinder(Ascetic.MODID), //forge only
                AsceticGeneralConfig.INSTANCE
        );
    }

}
