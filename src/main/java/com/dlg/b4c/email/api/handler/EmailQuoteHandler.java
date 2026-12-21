package com.dlg.b4c.email.api.handler;

import java.io.IOException;

import org.apache.http.HttpStatus;

import com.amazonaws.util.StringUtils;
import com.dlg.b4c.email.api.common.domain.Error;
import com.dlg.b4cgateway.sam.commons.domain.GatewayResponse;
import com.dlg.b4cgateway.sam.commons.domain.Request;
import com.dlg.b4cgateway.sam.commons.handler.BaseHandler;
import com.dlg.b4cgateway.sam.commons.service.B4CHttpService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.dlg.b4cgateway.sam.commons.util.ApiPaths;

public class EmailQuoteHandler extends BaseHandler {

	private static final String HTTP_METHOD = "POST";
	private final B4CHttpService httpService;
	private final String baseUrl;
	private final String resourcePath;
	private ObjectMapper objectMapper = new ObjectMapper();

	public EmailQuoteHandler(final String baseUrl, final String resourcePath, final B4CHttpService httpService) {
		super(HTTP_METHOD, ApiPaths.EMAIL_QUOTE_PATH);
		this.baseUrl = baseUrl;
		this.httpService = httpService;
		this.resourcePath = resourcePath;
	}

	@Override
	public GatewayResponse respond(Request request) {

		String input = (String) request.getInput().get("body");

		if (StringUtils.isNullOrEmpty(input)) {
			return GatewayResponse.convertFromHttpStatus(HttpStatus.SC_BAD_REQUEST);
		}

		if (!isValidJSON(input)) {
			return GatewayResponse.convertFromHttpStatus(HttpStatus.SC_BAD_REQUEST, Error.INVALID_JSON.toJson());
		}

		final String uri = baseUrl + resourcePath;
		
		return httpService.post(uri, input, request);
	}

	public boolean isValidJSON(String mayBeJson) {
		try {
			objectMapper.readTree(mayBeJson);
			return true;
		} catch (IOException e) {
			return false;
		}
	}
}
