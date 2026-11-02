package org.violetmoon.ascetic.base;

import org.violetmoon.zeta.client.ZetaClient;
import org.violetmoon.zeta.util.ZetaSide;
import org.violetmoon.zetaimplforge.client.ForgeZetaClient;

public class AsceticClient {

	static {
		if (Ascetic.ZETA.side == ZetaSide.SERVER) {
			throw new IllegalAccessError("SOMEONE LOADED AsceticClient ON THE SERVER!!!! DON'T DO THAT!!!!!!");
		}
	}
	
    public static final ZetaClient ZETA_CLIENT = new ForgeZetaClient(Ascetic.ZETA);

}
