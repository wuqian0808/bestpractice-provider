package com.czb.bestpractice.provider.api.out;

import java.io.Serializable;
import java.math.BigDecimal;

public class PriceResponse implements Serializable {
    private String requestId;
    private BigDecimal price;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
