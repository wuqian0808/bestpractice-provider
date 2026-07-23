package com.czb.bestpractice.provider.listener;

import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.common.lang.ShutdownHookCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Activate
public class ProviderBizShutdownCallback implements ShutdownHookCallback {
    private static final Logger LOGGER = LoggerFactory.getLogger(ProviderBizShutdownCallback.class);

    @Override
    public void callback() throws Throwable {
        // 这边只是展示，因为在DUBBO PROTOCOL中已经对QOSWRAPPER DESTROY了，QOS NETTY SERVER已经关闭
        LOGGER.info("App Biz Stop");
        ProviderReadyListener.ready.set(false);
        ProviderStartupListener.live.set(false);
    }
}
