package com.czb.bestpractice.provider.impl;

import com.czb.bestpractice.provider.api.in.HelloCascadeRequest;
import com.czb.bestpractice.provider.api.in.PriceRequest;
import com.czb.bestpractice.provider.api.out.HelloCascadeResponse;
import com.czb.bestpractice.provider.api.out.PriceResponse;
import com.czb.bestpractice.provider.api.service.HelloCascadeService;
import com.czb.bestpractice.provider.api.service.PriceService;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.net.InetAddress;
import java.net.UnknownHostException;

import org.apache.dubbo.common.utils.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.rpc.RpcContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@DubboService
public class HelloCascadeServiceImpl implements HelloCascadeService {
    private static final Logger LOGGER = LoggerFactory.getLogger(HelloCascadeServiceImpl.class);

    @DubboReference
    private PriceService priceService;

    protected String pid;

    @Override
    public HelloCascadeResponse hellocasecade(HelloCascadeRequest request) {
        LOGGER.info("hellocasecade request begin, requestId={}, name={}", request.getRequestId(), request.getName());
        LOGGER.info("rpcctx={}", RpcContext.getServerAttachment().getObjectAttachments().toString());

        PriceRequest priceRequest = new PriceRequest();
        priceRequest.setRequestId(request.getRequestId());
        priceRequest.setSkuCode("HELLO");
        PriceResponse priceResponse = priceService.price(priceRequest);

        HelloCascadeResponse response = new HelloCascadeResponse();
        response.setRequestId(request.getRequestId());
        response.setMessage("hello " + request.getName());
        response.setPrice(priceResponse.getPrice());
        response.setProviderInstance(resolveHostName() + "-" + getPid());
        LOGGER.info("hellocasecade request end, requestId={}, request={}. instance={}", response.getRequestId(), request, response.getProviderInstance());
        return response;
    }

    private String resolveHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException ex) {
            return "unknown";
        }
    }

    protected synchronized String getPid() {
        if (StringUtils.isNotEmpty(pid)) {
            return pid;
        }
        RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
        pid = runtimeMXBean.getPid() + "";
        return pid;
    }
}
