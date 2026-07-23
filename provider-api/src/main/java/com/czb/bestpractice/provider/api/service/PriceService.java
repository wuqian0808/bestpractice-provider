package com.czb.bestpractice.provider.api.service;

import com.czb.bestpractice.provider.api.in.PriceRequest;
import com.czb.bestpractice.provider.api.out.PriceResponse;

public interface PriceService {
    PriceResponse price(PriceRequest request);
}
