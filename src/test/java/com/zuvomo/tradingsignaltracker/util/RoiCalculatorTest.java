package com.zuvomo.tradingsignaltracker.util;

import com.zuvomo.tradingsignaltracker.enums.Direction;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RoiCalculatorTest {

    @Test
    void testBuyRoi() {

        BigDecimal roi = RoiCalculator.calculate(
                Direction.BUY,
                BigDecimal.valueOf(100),
                BigDecimal.valueOf(120)
        );

        assertEquals(BigDecimal.valueOf(20.00).setScale(2), roi);
    }

    @Test
    void testSellRoi() {

        BigDecimal roi = RoiCalculator.calculate(
                Direction.SELL,
                BigDecimal.valueOf(100),
                BigDecimal.valueOf(80)
        );

        assertEquals(BigDecimal.valueOf(20.00).setScale(2), roi);
    }
}