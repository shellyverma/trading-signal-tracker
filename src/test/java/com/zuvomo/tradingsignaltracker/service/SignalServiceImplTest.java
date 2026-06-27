package com.zuvomo.tradingsignaltracker.service;

import com.zuvomo.tradingsignaltracker.dto.SignalRequest;
import com.zuvomo.tradingsignaltracker.entity.Signal;
import com.zuvomo.tradingsignaltracker.enums.Direction;
import com.zuvomo.tradingsignaltracker.enums.SignalStatus;
import com.zuvomo.tradingsignaltracker.repository.SignalRepository;
import com.zuvomo.tradingsignaltracker.service.impl.SignalServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SignalServiceImplTest {

    @Mock
    private SignalRepository signalRepository;

    @Mock
    private BinanceService binanceService;

    @InjectMocks
    private SignalServiceImpl signalService;

    @Test
    void testInvalidBuySignal() {

        SignalRequest request = new SignalRequest();

        request.setSymbol("BTCUSDT");
        request.setDirection(Direction.BUY);
        request.setEntryPrice(BigDecimal.valueOf(100));
        request.setStopLoss(BigDecimal.valueOf(120));
        request.setTargetPrice(BigDecimal.valueOf(150));
        request.setEntryTime(LocalDateTime.now());
        request.setExpiryTime(LocalDateTime.now().plusHours(1));

        assertThrows(RuntimeException.class,
                () -> signalService.createSignal(request));
    }

    @Test
    void testInvalidSellSignal() {

        SignalRequest request = new SignalRequest();

        request.setSymbol("BTCUSDT");
        request.setDirection(Direction.SELL);
        request.setEntryPrice(BigDecimal.valueOf(100));
        request.setStopLoss(BigDecimal.valueOf(90));
        request.setTargetPrice(BigDecimal.valueOf(70));
        request.setEntryTime(LocalDateTime.now());
        request.setExpiryTime(LocalDateTime.now().plusHours(1));

        assertThrows(RuntimeException.class,
                () -> signalService.createSignal(request));
    }

}