package org.violetmoon.ascetic.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;

@ZetaLoadModule(category = "test")
public class TestModule extends ZetaModule {

    @Override
    public void postConstruct() {
        Ascetic.LOGGER.info("hello from test module");
    }

}
