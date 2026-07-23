package com.czb.bestpractice.provider.api.in;

import java.io.Serializable;

public class PriceRequest implements Serializable {
    private String requestId;
    private String skuCode;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getSkuCode() {
        return skuCode;
    }

    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }
}
