package org.violetmoon.ascetic.base;

import org.apache.logging.log4j.LogManager;
import org.slf4j.Logger;
import org.violetmoon.ascetic.base.proxy.ClientProxy;
import org.violetmoon.ascetic.base.proxy.CommonProxy;
import org.violetmoon.zeta.Zeta;
import org.violetmoon.zeta.multiloader.Env;
import org.violetmoon.zetaimplforge.ForgeZeta;

import com.mojang.logging.LogUtils;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Ascetic.MOD_ID)
public class Ascetic {

    public static final String MOD_ID = "ascetic";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final Zeta ZETA = new ForgeZeta(MOD_ID, LogManager.getLogger("ascetic-zeta"));
    
    public static final String MODULE_REMOVALS = "removals";
    public static final String MODULE_REVAMPS = "revamps";
    public static final String MODULE_REPURPOSES = "repurposes";

    public static Ascetic instance;
    public static CommonProxy proxy;

    public Ascetic(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;

        ZETA.start();

        proxy = Env.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
        proxy.start();
    }
    
    public static ResourceLocation asResource(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

}
