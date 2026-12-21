package com.dlg.b4c.email.api.config;

import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnvironmentTest {

    @Test
    void getEsbBaseUrl_ShouldReturnEsbBaseUrlProperty() {
        Environment environment = new TestEnvironment(Map.of(
                "ESB_BASE_URL", "https://b4c-r1c-e2e-mulesoft-alb.int.testb4c.awsplatform.co.uk",
                "EMAIL_QUOTE_URL", "/PolicyQuotes/emailQuote",
                "BASIC_AUTH_TOKEN", "dummytoken"
        ));

        assertEquals("https://b4c-r1c-e2e-mulesoft-alb.int.testb4c.awsplatform.co.uk", environment.getEsbBaseUrl());
        assertEquals("/PolicyQuotes/emailQuote", environment.getEmailQuoteUrl());
    }
}

