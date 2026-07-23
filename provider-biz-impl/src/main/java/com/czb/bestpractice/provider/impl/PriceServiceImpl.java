package com.czb.bestpractice.provider.impl;

import com.czb.bestpractice.provider.api.in.PriceRequest;
import com.czb.bestpractice.provider.api.out.PriceResponse;
import com.czb.bestpractice.provider.api.service.PriceService;
import java.math.BigDecimal;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.rpc.RpcContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@DubboService
public class PriceServiceImpl implements PriceService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PriceServiceImpl.class);

    @Override
    public PriceResponse price(PriceRequest request) {
        LOGGER.info("price request begin, requestId={}, skuCode={}", request.getRequestId(), request.getSkuCode());
        LOGGER.info("rpcctx={}", RpcContext.getServerAttachment().getObjectAttachments().toString());
        PriceResponse response = new PriceResponse();
        response.setRequestId(request.getRequestId());
        response.setPrice(new BigDecimal("19.90"));
        LOGGER.info("price request end, requestId={}, price={}", response.getRequestId(), response.getPrice());
        return response;
    }
}
