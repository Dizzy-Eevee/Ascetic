package org.violetmoon.ascetic.base;

import org.apache.logging.log4j.LogManager;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

import org.violetmoon.ascetic.base.proxy.ClientProxy;
import org.violetmoon.ascetic.base.proxy.CommonProxy;
import org.violetmoon.zeta.Zeta;
import org.violetmoon.zeta.multiloader.Env;
import org.violetmoon.zetaimplforge.ForgeZeta;

@Mod(Ascetic.MODID)
public class Ascetic {

    public static final String MODID = "ascetic";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final Zeta ZETA = new ForgeZeta(MODID, LogManager.getLogger("ascetic-zeta"));
    
    public static final String MODULE_REMOVALS = "removals";

    public static Ascetic instance;
    public static CommonProxy proxy;

    public Ascetic(IEventBus modEventBus, ModContainer modContainer) {
        instance = this;

        ZETA.start();

        proxy = Env.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);
        proxy.start();
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

}
