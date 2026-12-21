package com.dlg.b4c.email.api.handler;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import com.amazonaws.HttpMethod;
import com.amazonaws.services.lambda.runtime.Context;
import com.dlg.b4c.email.api.config.Environment;
import com.dlg.b4c.email.api.config.TestEnvironment;
import com.dlg.b4cgateway.sam.commons.domain.GatewayResponse;
import com.dlg.b4cgateway.sam.commons.sessions.SessionsApi;

class EmailApiHandlerIT {

	private AutoCloseable mocks;

	private static final String RESOURCE_FIELD_NAME = "resource";
	private static final String BODY_FIELD_NAME = "body";
	private static final String HTTP_METHOD_FIELD_NAME = "httpMethod";
	private static final String EMAIL_QUOTE_PATH = "/email/quote";

	private EmailApiHandler tested;

	@Mock
	private SessionsApi sessionsApi;

	@BeforeEach
	void setUp() {
		mocks = MockitoAnnotations.openMocks(this);

		tested = new EmailApiHandler() {
			@Override
			public Environment createEnvironment() {
				TestEnvironment env = new TestEnvironment( Map.of(
					"ESB_BASE_URL", "https://b4c-r1c-e2e-mulesoft-alb.int.testb4c.awsplatform.co.uk",
					"EMAIL_QUOTE_URL", "/PolicyQuotes/emailQuote",
					"BASIC_AUTH_TOKEN", "dummytoken"
				));
        		env.setSessionsApi( sessionsApi );
        		return env;
			}
		};
	}

	private GatewayResponse emailQuote(String input) {
		Map<Object, Object> emailQuoteInput = new HashMap<>();
		emailQuoteInput.put(RESOURCE_FIELD_NAME, EMAIL_QUOTE_PATH);
		emailQuoteInput.put(HTTP_METHOD_FIELD_NAME, HttpMethod.POST);
		emailQuoteInput.put(BODY_FIELD_NAME, input);
		return tested.handleRequest(emailQuoteInput, mockedContext());
	}

	@Disabled("To do check this later")
	@Test
	void shouldSendQuoteEmailSuccessfully() {
		String input = "{\"jsonrpc\":\"2.0\",\"method\":\"emailQuote\",\"params\":[{\"quoteID\":\"0002334286\",\"quoteRef_dlg\":\"DLI20000000521\",\"periodPublicId_dlg\":\"r1ce2e:124-comp\"}]}";
		String output = "{\"jsonrpc\": \"2.0\"}";
		GatewayResponse gatewayResponse = emailQuote(input);
		assertThat(gatewayResponse.getStatusCode()).isEqualTo(HttpStatus.SC_OK);
		assertThat(gatewayResponse.getBody()).isEqualTo(output);
	}

	@Test
	void shouldReturn500Correctly(){
		String input = "{\"jsonrpc\":\"2.0\",\"method\":\"emailQuoteX\",\"params\":[{\"quoteID\":\"0002334286\",\"quoteRef_dlg\":\"DLI20000000521\",\"periodPublicId_dlg\":\"r1ce2e:124-comp\"}]}";
		String output = """
				  {
				    "Error": {
				      "errorCode": "S002",
				      "errorType": "Fatal",
				      "errorSummary": "Service unavailable",
				      "errorDesc": "Service unavailable",
				      "errorSeverity": "4"
				    }
				  }""";
		GatewayResponse gatewayResponse = emailQuote(input);
		assertThat(gatewayResponse.getStatusCode()).isEqualTo(HttpStatus.SC_INTERNAL_SERVER_ERROR);
		assertThat(gatewayResponse.getBody()).isEqualTo(output);
	}

	@Test
	@Disabled("To do check this later")
	void shouldReturn400Correctly() {
		String input = "{\"jsonrpc\":\"2.0\",\"params\":[{\"quoteID\":\"0002334286\",\"quoteRef_dlg\":\"DLI20000000521\",\"periodPublicId_dlg\":\"r1ce2e:124-comp\"}]}";
		String output = "{\"Error\": {\"errorCode\": \"M001\", \"errorType\": \"Fatal\", \"errorSummary\": \"Bad Request\", \"errorDesc\": \"The server cannot or will not process the request due to an apparent client error\", \"errorSeverity\": \"5\"}}";
		GatewayResponse gatewayResponse = emailQuote(input);
		assertThat(gatewayResponse.getStatusCode()).isEqualTo(HttpStatus.SC_BAD_REQUEST);
		assertThat(gatewayResponse.getBody()).isEqualTo(output);
	}

	private Context mockedContext() {
		Context context = Mockito.mock(Context.class);
		when(context.getAwsRequestId()).thenReturn(UUID.randomUUID().toString());
		return context;
	}

	@AfterEach
	void tearDown() throws Exception {
		mocks.close();
	}

}
