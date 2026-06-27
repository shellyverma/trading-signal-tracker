package com.zuvomo.tradingsignaltracker.service.impl;

import com.zuvomo.tradingsignaltracker.enums.Direction;
import com.zuvomo.tradingsignaltracker.service.BinanceService;
import com.zuvomo.tradingsignaltracker.util.RoiCalculator;
import java.math.BigDecimal;
import com.zuvomo.tradingsignaltracker.exception.BadRequestException;
import com.zuvomo.tradingsignaltracker.dto.SignalRequest;
import com.zuvomo.tradingsignaltracker.dto.SignalResponse;
import com.zuvomo.tradingsignaltracker.entity.Signal;
import com.zuvomo.tradingsignaltracker.enums.SignalStatus;
import com.zuvomo.tradingsignaltracker.exception.ResourceNotFoundException;
import com.zuvomo.tradingsignaltracker.repository.SignalRepository;
import com.zuvomo.tradingsignaltracker.service.SignalService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SignalServiceImpl implements SignalService {

    private final SignalRepository signalRepository;

    private final BinanceService binanceService;

    public SignalServiceImpl(SignalRepository signalRepository,
                             BinanceService binanceService) {

        this.signalRepository = signalRepository;
        this.binanceService = binanceService;
    }
    private void validateSignal(SignalRequest request) {

        // BUY Validation
        if (request.getDirection().name().equals("BUY")) {

            if (request.getStopLoss().compareTo(request.getEntryPrice()) >= 0) {
                throw new BadRequestException(
                        "For BUY signal, Stop Loss must be less than Entry Price");
            }

            if (request.getTargetPrice().compareTo(request.getEntryPrice()) <= 0) {
                throw new BadRequestException(
                        "For BUY signal, Target Price must be greater than Entry Price");
            }

        }

        // SELL Validation
        if (request.getDirection().name().equals("SELL")) {

            if (request.getStopLoss().compareTo(request.getEntryPrice()) <= 0) {
                throw new BadRequestException(
                        "For SELL signal, Stop Loss must be greater than Entry Price");
            }

            if (request.getTargetPrice().compareTo(request.getEntryPrice()) >= 0) {
                throw new BadRequestException(
                        "For SELL signal, Target Price must be less than Entry Price");
            }

        }

        // Time Validation
        if (!request.getExpiryTime().isAfter(request.getEntryTime())) {
            throw new BadRequestException(
                    "Expiry Time must be after Entry Time");
        }

        if (request.getEntryTime().isBefore(LocalDateTime.now().minusHours(24))) {
            throw new BadRequestException(
                    "Entry Time cannot be older than 24 hours");
        }

    }


    private SignalResponse mapToResponse(Signal signal) {

        return SignalResponse.builder()
                .id(signal.getId())
                .symbol(signal.getSymbol())
                .direction(signal.getDirection())
                .entryPrice(signal.getEntryPrice())
                .stopLoss(signal.getStopLoss())
                .targetPrice(signal.getTargetPrice())
                .entryTime(signal.getEntryTime())
                .expiryTime(signal.getExpiryTime())
                .createdAt(signal.getCreatedAt())
                .status(signal.getStatus())
                .realizedRoi(signal.getRealizedRoi())
                .build();
    }

    @Override
    public SignalResponse createSignal(SignalRequest request) {

        validateSignal(request);

        Signal signal = Signal.builder()
                .symbol(request.getSymbol().toUpperCase())
                .direction(request.getDirection())
                .entryPrice(request.getEntryPrice())
                .stopLoss(request.getStopLoss())
                .targetPrice(request.getTargetPrice())
                .entryTime(request.getEntryTime())
                .expiryTime(request.getExpiryTime())
                .createdAt(LocalDateTime.now())
                .status(SignalStatus.OPEN)
                .build();

        Signal savedSignal = signalRepository.save(signal);

        return mapToResponse(savedSignal);
    }

    @Override
    public List<SignalResponse> getAllSignals() {
        List<Signal> signals = signalRepository.findAll();

        return signals.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SignalResponse getSignalById(Long id) {
        Signal signal = signalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Signal not found"));

        return mapToResponse(signal);
    }

    @Override
    public void deleteSignal(Long id) {
        Signal signal = signalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Signal not found"));

        signalRepository.delete(signal);

    }

    @Override
    public SignalResponse getSignalStatus(Long id) {

        Signal signal = signalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Signal not found"));

        // Final states never change
        if (signal.getStatus() == SignalStatus.TARGET_HIT
                || signal.getStatus() == SignalStatus.STOPLOSS_HIT
                || signal.getStatus() == SignalStatus.EXPIRED) {

            return mapToResponse(signal);
        }

        BigDecimal currentPrice =
                binanceService.getCurrentPrice(signal.getSymbol());

        BigDecimal roi =
                RoiCalculator.calculate(
                        signal.getDirection(),
                        signal.getEntryPrice(),
                        currentPrice);

        signal.setRealizedRoi(roi);
        // BUY Logic
        if (signal.getDirection() == Direction.BUY) {

            if (currentPrice.compareTo(signal.getTargetPrice()) >= 0) {
                signal.setStatus(SignalStatus.TARGET_HIT);
            } else if (currentPrice.compareTo(signal.getStopLoss()) <= 0) {
                signal.setStatus(SignalStatus.STOPLOSS_HIT);
            }
        }

// SELL Logic
        if (signal.getDirection() == Direction.SELL) {

            if (currentPrice.compareTo(signal.getTargetPrice()) <= 0) {
                signal.setStatus(SignalStatus.TARGET_HIT);
            } else if (currentPrice.compareTo(signal.getStopLoss()) >= 0) {
                signal.setStatus(SignalStatus.STOPLOSS_HIT);
            }
        }

// Expiry Logic
        if (LocalDateTime.now().isAfter(signal.getExpiryTime())
                && signal.getStatus() == SignalStatus.OPEN) {

            signal.setStatus(SignalStatus.EXPIRED);
        }



        signalRepository.save(signal);

        return mapToResponse(signal);
    }
}