package org.covaid.mobile.push;

import java.io.IOException;
import java.util.Properties;

import org.condast.commons.project.IConfig;
import org.condast.commons.project.IConfigBuilder;
import org.condast.js.push.core.AbstractPush;
import org.condast.js.push.core.advice.Advice;
import org.condast.js.push.core.advice.IAdvice;
import org.covaid.mobile.core.Dispatcher;

public class Push extends AbstractPush{

	private static final String S_COVAID = "COVAID"; 
	private static String CONTEXT = "covaid/mobile";
	private static final String S_PUSH = "push"; 

	private static Push push = new Push(); 
	
	private Properties properties;
	
	private Push() {
		super( S_COVAID );
		try {
			Dispatcher dispatcher = Dispatcher.getInstance();
			properties = dispatcher.getConfigProvider().getConfig( S_COVAID);
			super.setPublicKey(getPublicKey());
			super.setPrivateKey(getPrivateKey());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static final Push getInstance() {
		return push;
	}

	public void initialise() throws IOException {
		super.initialise(getServerContext(S_PUSH));
	}

	public String getPublicKey() {
		String key = properties.getProperty(IConfigBuilder.Nodes.PUBLIC_KEY.name());
		return key;
	}

	public String getPrivateKey() {
		return properties.getProperty(IConfigBuilder.Nodes.PRIVATE_KEY.name());
	}

	public String getServerContext( String service ) {
		Dispatcher dispatcher = Dispatcher.getInstance();
		IConfig config = dispatcher.getConfigProvider().getConfiguration();
		String serverContext = config.getServerContext();
		return serverContext+ CONTEXT +"/" + service ;		
	}
	
	public IAdvice createAdvice( long subscriptionId, long adviceId, String identifier, IAdvice.AdviceTypes type, String member, String text, String icon, String badge, int repeat) {
		return new Advice( subscriptionId, adviceId, identifier, member, type, text, icon, badge, repeat );
	}
}
