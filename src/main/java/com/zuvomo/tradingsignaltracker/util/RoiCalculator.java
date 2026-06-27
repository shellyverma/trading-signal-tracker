package com.zuvomo.tradingsignaltracker.util;

import com.zuvomo.tradingsignaltracker.enums.Direction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class RoiCalculator {

    public static BigDecimal calculate(
            Direction direction,
            BigDecimal entryPrice,
            BigDecimal currentPrice) {

        BigDecimal roi;

        if (direction == Direction.BUY) {

            roi = currentPrice.subtract(entryPrice)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(entryPrice, 2, RoundingMode.HALF_UP);

        } else {

            roi = entryPrice.subtract(currentPrice)
                    .multiply(BigDecimal.valueOf(100))
                    .divide(entryPrice, 2, RoundingMode.HALF_UP);

        }

        return roi;
    }
}