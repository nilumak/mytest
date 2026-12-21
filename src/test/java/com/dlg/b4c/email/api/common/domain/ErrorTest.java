package com.dlg.b4c.email.api.common.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ErrorTest {

    @Test
    void builder_ShouldSetErrorMessage() {
        Error error = Error.builder().withErrorMessage("Something went wrong").build();

        assertNotNull(error);
        assertEquals("Something went wrong", error.getErrorMessage());
    }

    @Test
    void builder_WithNoMessage_ShouldReturnNullErrorMessage() {
        Error error = Error.builder().build();

        assertNotNull(error);
        assertNull(error.getErrorMessage());
    }

    @Test
    void defaultConstructor_ShouldCreateErrorWithNullMessage() {
        Error error = new Error();

        assertNotNull(error);
        assertNull(error.getErrorMessage());
    }

    @Test
    void resourceNotFound_ShouldHaveExpectedMessage() {
        assertEquals("Resource not found", Error.RESOURCE_NOT_FOUND.getErrorMessage());
    }

    @Test
    void sessionIdMissing_ShouldHaveExpectedMessage() {
        assertEquals("Session id is missing", Error.SESSION_ID_MISSING.getErrorMessage());
    }

    @Test
    void requestBodyMissing_ShouldHaveExpectedMessage() {
        assertEquals("Request body is missing", Error.REQUEST_BODY_MISSING.getErrorMessage());
    }

    @Test
    void invalidJson_ShouldHaveExpectedMessage() {
        assertEquals("Invalid JSON input", Error.INVALID_JSON.getErrorMessage());
    }

    @Test
    void toJson_ShouldReturnJsonRepresentationOfError() {
        Error error = Error.builder().withErrorMessage("boom").build();

        String json = error.toJson();

        assertNotNull(json);
        assertTrue(json.contains("\"errorMessage\""));
        assertTrue(json.contains("\"boom\""));
    }

    @Test
    void toJson_ForPredefinedError_ShouldSerializeMessage() {
        String json = Error.RESOURCE_NOT_FOUND.toJson();

        assertEquals("{\"errorMessage\":\"Resource not found\"}", json);
    }
}

