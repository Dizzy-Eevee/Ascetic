package org.violetmoon.ascetic.base.proxy;

import org.violetmoon.ascetic.base.AsceticClient;

public class ClientProxy extends CommonProxy {

	@Override
	public void start() {
		super.start();
		
		// mock call to force-classload AsceticClient so ZetaClient is initialized 
		AsceticClient.ZETA_CLIENT.asZeta();
	}
	
}
