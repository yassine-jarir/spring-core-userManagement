package com.userManagement.config;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

        @Override
        protected Class<?>[] getRootConfigClasses() {
            return new Class<?>[] { PersistenceConfig.class };
        }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class<?>[] { WebConfig.class };
    }

    // dispatcher take each http request that starts with /api/ to controller.
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/api/*" };
    }
}