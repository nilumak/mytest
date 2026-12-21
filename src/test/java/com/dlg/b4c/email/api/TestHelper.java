package com.dlg.b4c.email.api;

import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import org.mockito.Mockito;

import com.amazonaws.services.lambda.runtime.ClientContext;
import com.amazonaws.services.lambda.runtime.CognitoIdentity;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.appdynamics.serverless.tracers.aws.api.ExitCall;
import com.appdynamics.serverless.tracers.aws.api.Transaction;
import com.dlg.b4cgateway.sam.commons.ReflectionTestHelper;
import com.dlg.b4cgateway.sam.commons.domain.AppDynamicsWrapper;
import com.dlg.b4cgateway.sam.commons.domain.Request;

public class TestHelper {

	public static Request getRequest() {
		final Map<String,String> inputHeaders = new HashMap<>();
		final Map<Object,Object> input = new HashMap<>();
			input.put(Request.HEADERS, inputHeaders);
		return getRequest(input);
	}

	public static Request getRequest(final Map<Object,Object> input) {
		final Request request = new Request(input, getContextWithRequestId("requestId"));

		final AppDynamicsWrapper appDynamicsWrapper = new AppDynamicsWrapper();
		ReflectionTestHelper.setField(request, "appDynamicsWrapper", appDynamicsWrapper);
		
		final ExitCall mockExitCall = Mockito.mock(ExitCall.class);
			when(mockExitCall.getCorrelationHeader()).thenReturn("dummy_correlation_header");

		final Transaction mockTransaction = Mockito.mock(Transaction.class);
			when(mockTransaction.createExitCall(anyString(), anyMap())).thenReturn(mockExitCall);

		ReflectionTestHelper.setField(appDynamicsWrapper, "transaction", mockTransaction);

		return request;
	}

	public static Context getContextWithRequestId(final String requestId) {
        return new Context() {
            @Override public String getAwsRequestId() { return requestId; }
            @Override public String getLogGroupName() { return null; }
            @Override public String getLogStreamName() { return null; }
            @Override public String getFunctionName() { return null; }
            @Override public String getFunctionVersion() { return null; }
            @Override public String getInvokedFunctionArn() { return null; }
            @Override public CognitoIdentity getIdentity() { return null; }
            @Override public ClientContext getClientContext() { return null; }
            @Override public int getRemainingTimeInMillis() { return 0; }
            @Override public int getMemoryLimitInMB() { return 0; }
            @Override public LambdaLogger getLogger() { return null; }
        };
	}
}