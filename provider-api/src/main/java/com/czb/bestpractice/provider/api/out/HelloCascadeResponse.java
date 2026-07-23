package com.czb.bestpractice.provider.api.out;

import java.io.Serializable;
import java.math.BigDecimal;

public class HelloCascadeResponse implements Serializable {
    private String requestId;
    private String message;
    private BigDecimal price;
    private String providerInstance;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getProviderInstance() {
        return providerInstance;
    }

    public void setProviderInstance(String providerInstance) {
        this.providerInstance = providerInstance;
    }
}
