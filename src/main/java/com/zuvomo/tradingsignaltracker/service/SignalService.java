package com.zuvomo.tradingsignaltracker.service;

import com.zuvomo.tradingsignaltracker.dto.SignalRequest;
import com.zuvomo.tradingsignaltracker.dto.SignalResponse;

import java.util.List;

public interface SignalService {

    SignalResponse createSignal(SignalRequest request);

    List<SignalResponse> getAllSignals();

    SignalResponse getSignalById(Long id);

    void deleteSignal(Long id);

    SignalResponse getSignalStatus(Long id);
}