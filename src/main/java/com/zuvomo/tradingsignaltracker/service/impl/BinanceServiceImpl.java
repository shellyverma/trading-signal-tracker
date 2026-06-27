package com.zuvomo.tradingsignaltracker.service.impl;

import com.zuvomo.tradingsignaltracker.dto.BinancePriceResponse;
import com.zuvomo.tradingsignaltracker.service.BinanceService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

@Service
public class BinanceServiceImpl implements BinanceService {

    private final RestClient restClient;

    public BinanceServiceImpl(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://api.binance.com")
                .build();
    }

    @Override
    public BigDecimal getCurrentPrice(String symbol) {

        BinancePriceResponse response = restClient.get()
                .uri("/api/v3/ticker/price?symbol={symbol}", symbol)
                .retrieve()
                .body(BinancePriceResponse.class);

        if (response == null) {
            throw new RuntimeException("Unable to fetch price from Binance");
        }

        return new BigDecimal(response.getPrice());
    }
}