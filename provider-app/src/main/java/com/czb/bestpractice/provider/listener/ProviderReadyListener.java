package com.czb.bestpractice.provider.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@Order(Ordered.LOWEST_PRECEDENCE)
public class ProviderReadyListener implements ApplicationListener<ApplicationReadyEvent> {
    protected static AtomicBoolean ready = new AtomicBoolean(false);
    private static final Logger LOGGER = LoggerFactory.getLogger(ProviderReadyListener.class);


    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        if (ready.get()) {
            return;
        }
        try {
            TimeUnit.SECONDS.sleep(5);
        } catch (Throwable e) {
            //
        }
        // ApplicationReadyEvent 时，springboot actuator readiness也ok了
        LOGGER.info("App Biz Ready");
        ready.compareAndSet(false, true);
    }
}
