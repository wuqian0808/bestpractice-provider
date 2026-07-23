package com.czb.bestpractice.provider.listener;

import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.qos.probe.LivenessProbe;


@Activate
public class ProviderBizLivenessProbe implements LivenessProbe {
    @Override
    public boolean check() {
        return ProviderStartupListener.live.get();
    }
}
