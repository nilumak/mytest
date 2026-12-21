package com.dlg.b4c.email.api.config;

import java.util.Map;

import com.dlg.b4cgateway.sam.commons.ReflectionTestHelper;
import com.dlg.b4cgateway.sam.commons.config.PropertyProvider;
import com.dlg.b4cgateway.sam.commons.sessions.SessionsApi;

/**
 * Unit tests that instantiate the main Api class (ie, the one that that extends BaseApi) will attempt to load properties
 * directly from AWS Parameter Store. To prevent that and to return a mocked set of properties, an instance of this
 * class can be returned from an overridden createEnvironment() method when creating the Api object to test.
 */
public class TestEnvironment extends Environment {

	private SessionsApi testSessionsApi;
	
	public TestEnvironment(final Map<String, String> testProps) {
		ReflectionTestHelper.setField(this, "propertyProvider", new PropertyProvider() {
			@Override
			public Map<String, String> loadProps(String propsKey) {
				return testProps;
			}
		});
	}

	public void setSessionsApi(SessionsApi testSessionsApi) {
		this.testSessionsApi = testSessionsApi;
	}

	@Override
	protected SessionsApi createSessionsApi() {
		return (testSessionsApi==null) ? super.createSessionsApi() : testSessionsApi;
	}	

	@Override
	protected String getPropsKey() {
		return "unitTestEnvKey";
	}
}
