package com.zuvomo.tradingsignaltracker.dto;

import com.zuvomo.tradingsignaltracker.enums.Direction;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SignalRequest {

    @NotBlank(message = "Symbol is required")
    private String symbol;

    @NotNull(message = "Direction is required")
    private Direction direction;

    @NotNull(message = "Entry price is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal entryPrice;

    @NotNull(message = "Stop loss is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal stopLoss;

    @NotNull(message = "Target price is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal targetPrice;

    @NotNull(message = "Entry time is required")
    private LocalDateTime entryTime;

    @NotNull(message = "Expiry time is required")
    private LocalDateTime expiryTime;
}