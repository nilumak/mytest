package com.dlg.b4c.email.api.handler;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.Collections;

import org.apache.http.HttpStatus;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.dlg.b4c.email.api.TestHelper;
import com.dlg.b4cgateway.sam.commons.domain.GatewayResponse;
import com.dlg.b4cgateway.sam.commons.domain.Request;
import com.dlg.b4cgateway.sam.commons.service.B4CHttpService;

public class EmailQuoteHandlerTest {

	private AutoCloseable mocks;

	@Mock
	private B4CHttpService httpService;

	private EmailQuoteHandler emailQuoteHandler;

	private final String baseUrl = "baseUrl";
	private final String resourcePath = "resourcePath";
	private final String requestBody = "{\"jsonrpc\":\"2.0\",\"method\":\"emailQuote\",\"params\":[{\"quoteID\":\"0000048835\",\"quoteRef_dlg\":\"PRV20000000014\",\"periodPublicId_dlg\":\"pc:701\"}]}";

	@BeforeEach
	 void setUp() {
		mocks = MockitoAnnotations.openMocks(this);
		emailQuoteHandler = new EmailQuoteHandler(baseUrl, resourcePath, httpService);

	}

	@Test
	 void shouldSendEmailSuccessfully()  {
		final Request request = TestHelper.getRequest(Collections.singletonMap("body", requestBody));
		GatewayResponse expected = GatewayResponse.convertFromHttpStatus(HttpStatus.SC_OK);
		when(httpService.post(baseUrl + resourcePath, requestBody, request)).thenReturn(expected);
		GatewayResponse actual = emailQuoteHandler.respond(request);
		assertThat(actual).isEqualTo(expected);
	}

	@Test
	 void shouldRespondWithErrorIfRequestBodyIsNull() {
		GatewayResponse actual = emailQuoteHandler.respond(TestHelper.getRequest(Collections.emptyMap()));
		assertThat(actual.getStatusCode()).isEqualTo(HttpStatus.SC_BAD_REQUEST);
		verifyNoMoreInteractions(httpService);
	}

	@Test
	 void shouldRespondWithErrorIfRequestBodyIsEmpty() {
		GatewayResponse actual = emailQuoteHandler.respond(TestHelper.getRequest(Collections.singletonMap("body", "")));
		assertThat(actual.getStatusCode()).isEqualTo(HttpStatus.SC_BAD_REQUEST);
		verifyNoMoreInteractions(httpService);
	}

	@AfterEach
	void tearDown() throws Exception {
		mocks.close();
	}
}
