package com.zuvomo.tradingsignaltracker.service;

import java.math.BigDecimal;

public interface BinanceService {

    BigDecimal getCurrentPrice(String symbol);

}