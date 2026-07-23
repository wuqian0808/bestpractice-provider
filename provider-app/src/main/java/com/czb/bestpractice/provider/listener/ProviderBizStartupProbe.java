package com.czb.bestpractice.provider.listener;

import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.qos.probe.StartupProbe;


@Activate
public class ProviderBizStartupProbe implements StartupProbe {
    @Override
    public boolean check() {
        return ProviderStartupListener.startup.get();
    }
}
