package com.dlg.b4c.email.api.common.domain;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Error {

	public static final Error RESOURCE_NOT_FOUND;
	public static final Error SESSION_ID_MISSING;
	public static final Error REQUEST_BODY_MISSING;
	public static final Error INVALID_JSON;

	static {
		RESOURCE_NOT_FOUND = Error.builder().withErrorMessage(erorrMsgFromTemplate(ErrorMsgTemplate.NOT_FOUND, "Resource")).build();
		SESSION_ID_MISSING = Error.builder().withErrorMessage(erorrMsgFromTemplate(ErrorMsgTemplate.MISSING, "Session id")).build();
		REQUEST_BODY_MISSING = Error.builder().withErrorMessage(erorrMsgFromTemplate(ErrorMsgTemplate.MISSING, "Request body")).build();
		INVALID_JSON = Error.builder().withErrorMessage("Invalid JSON input").build();
	}

	public Error() {
	}

	private String errorMessage;

	private Error(Builder builder) {
		this.errorMessage = builder.errorMessage;

	}

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {
		private String errorMessage;

		private Builder() {
		}

		public Builder withErrorMessage(String errorMessage) {
			this.errorMessage = errorMessage;
			return this;
		}

		public Error build() {
			return new Error(this);
		}
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public String toJson() {
		try {
			return new ObjectMapper().writeValueAsString(this);
		} catch (JsonProcessingException e) {
			throw new RuntimeException("Unable to convert Error to json");
		}
	}
	

	private enum ErrorMsgTemplate {
		
		MISSING("%s is missing"), 
		NOT_FOUND("%s not found"), 
		INVALID("%s is not valid");

		private String template;

		private ErrorMsgTemplate(String template) {
			this.template = template;
		}

		public String getTemplate() {
			return template;
		}
	}
	
	public static String erorrMsgFromTemplate(ErrorMsgTemplate template, Object... args) {
		return template.getTemplate().formatted(args);
	}
}
