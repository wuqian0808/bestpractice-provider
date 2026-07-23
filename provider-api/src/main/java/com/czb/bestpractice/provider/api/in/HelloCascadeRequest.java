package com.czb.bestpractice.provider.api.in;

import java.io.Serializable;
import java.util.Map;

public class HelloCascadeRequest implements Serializable {
    private String requestId;
    private String name;
    private Map<String, String> params;

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }
}
