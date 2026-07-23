package com.czb.bestpractice.provider.listener;

import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.qos.probe.ReadinessProbe;


@Activate
public class ProviderBizReadinessProbe implements ReadinessProbe {
    @Override
    public boolean check() {
        return ProviderReadyListener.ready.get();
    }
}
