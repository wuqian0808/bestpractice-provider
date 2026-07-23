package com.czb.bestpractice.provider.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

import java.util.concurrent.atomic.AtomicBoolean;

@Order(Ordered.LOWEST_PRECEDENCE)
public class ProviderStartupListener implements ApplicationListener<ApplicationStartedEvent> {
    protected static AtomicBoolean startup = new AtomicBoolean(false);
    private static final Logger LOGGER = LoggerFactory.getLogger(ProviderStartupListener.class);
    protected static AtomicBoolean live = new AtomicBoolean(false);


    @Override
    public void onApplicationEvent(ApplicationStartedEvent event) {
        if (live.get()) {
            return;
        }
        LOGGER.info("App Biz Started");
        startup.compareAndSet(false, true);
        live.compareAndSet(false,true);
    }
}
