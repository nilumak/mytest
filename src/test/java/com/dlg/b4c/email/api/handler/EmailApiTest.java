package com.dlg.b4c.email.api.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mockConstruction;

import java.util.List;

import com.dlg.b4c.email.api.config.Environment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.dlg.b4cgateway.sam.commons.handler.Handler;
import org.mockito.MockedConstruction;
import com.dlg.b4cgateway.sam.commons.service.B4CHttpServiceImpl;

class EmailApiTest {

    private EmailApiHandler emailApi;
    private Environment env;

    @BeforeEach
    void setUp() {
        emailApi = mock(EmailApiHandler.class, CALLS_REAL_METHODS);
        env = mock(Environment.class);
    }

    @Test
    void createEnvironment_ShouldReturnEnvironmentInstance() {
        Environment environment = emailApi.createEnvironment();

        assertNotNull(environment);
        assertInstanceOf(Environment.class, environment);
    }

    @Test
    void getHandlers_ShouldReturnTwoHandlers() {
        when(env.getEsbBaseUrl()).thenReturn("http://localhost");
        when(env.getEmailQuoteUrl()).thenReturn("/email");
        doReturn(env).when(emailApi).getEnvironment();

        try (MockedConstruction<B4CHttpServiceImpl> httpMock = mockConstruction(B4CHttpServiceImpl.class)) {
            List<Handler> handlers = emailApi.getHandlers();

            assertNotNull(handlers);
            assertEquals(1, handlers.size());
            assertInstanceOf(EmailQuoteHandler.class, handlers.get(0));
        }
    }
}
