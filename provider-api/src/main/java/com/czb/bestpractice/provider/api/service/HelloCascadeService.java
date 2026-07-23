package com.czb.bestpractice.provider.api.service;

import com.czb.bestpractice.provider.api.in.HelloCascadeRequest;
import com.czb.bestpractice.provider.api.out.HelloCascadeResponse;

public interface HelloCascadeService {
    HelloCascadeResponse hellocasecade(HelloCascadeRequest request);
}
