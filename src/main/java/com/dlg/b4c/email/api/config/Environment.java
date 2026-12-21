package com.dlg.b4c.email.api.config;

import com.dlg.b4cgateway.sam.commons.config.CommonEnvironment;

public class Environment extends CommonEnvironment {

	public String getEsbBaseUrl() {
		return getProperty("ESB_BASE_URL");
	}
	
	public String getEmailQuoteUrl() {
		return getProperty("EMAIL_QUOTE_URL");
	}
}