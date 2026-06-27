package com.zuvomo.tradingsignaltracker.dto;

import com.zuvomo.tradingsignaltracker.enums.Direction;
import com.zuvomo.tradingsignaltracker.enums.SignalStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class SignalResponse {

    private Long id;

    private String symbol;

    private Direction direction;

    private BigDecimal entryPrice;

    private BigDecimal stopLoss;

    private BigDecimal targetPrice;

    private LocalDateTime entryTime;

    private LocalDateTime expiryTime;

    private LocalDateTime createdAt;

    private SignalStatus status;

    private BigDecimal realizedRoi;
}