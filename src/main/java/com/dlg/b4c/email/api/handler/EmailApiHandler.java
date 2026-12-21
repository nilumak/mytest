package com.dlg.b4c.email.api.handler;

import java.util.ArrayList;
import java.util.List;

import com.dlg.b4c.email.api.config.Environment;
import com.dlg.b4cgateway.sam.commons.api.BaseApi;
import com.dlg.b4cgateway.sam.commons.handler.Handler;
import com.dlg.b4cgateway.sam.commons.service.B4CHttpService;
import com.dlg.b4cgateway.sam.commons.service.B4CHttpServiceImpl;

public class EmailApiHandler extends BaseApi<Environment> {

    public EmailApiHandler() {
    	getEnvironment().load(this);
    }

    @Override
    public Environment createEnvironment() {
    	return new Environment();
    }

    /*
     * IMPORTANT
     * =========
     * This concrete class should have no additional state stored in member variables, ie, no services, handlers, or other objects
     * should be stored in member variables - because this will fail in multi-use environments.
     * 
     * This getHandlers() method will be called for EACH of those multi-use envs and so anything created
     * in here must be stored in a map in the base class keyed by the environment name, or it must be
     * created in this method and returned as part of the handler list, or it must be discarded.
     */
    @Override
    public List<Handler> getHandlers() {
    	final List<Handler> handlers = new ArrayList<>();

    	final Environment env = getEnvironment();
    	final B4CHttpService httpService = new B4CHttpServiceImpl(env);

    	handlers.add(new EmailQuoteHandler(env.getEsbBaseUrl(), env.getEmailQuoteUrl(), httpService));

        return handlers;
    }
}
