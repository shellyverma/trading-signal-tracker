package com.zuvomo.tradingsignaltracker.controller;

import com.zuvomo.tradingsignaltracker.dto.SignalRequest;
import com.zuvomo.tradingsignaltracker.dto.SignalResponse;
import com.zuvomo.tradingsignaltracker.service.SignalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/signals")
public class SignalController {

    private final SignalService signalService;

    public SignalController(SignalService signalService) {
        this.signalService = signalService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SignalResponse createSignal(@Valid @RequestBody SignalRequest request) {
        return signalService.createSignal(request);
    }

    @GetMapping
    public List<SignalResponse> getAllSignals() {
        return signalService.getAllSignals();
    }

    @GetMapping("/{id}")
    public SignalResponse getSignalById(@PathVariable Long id) {
        return signalService.getSignalById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSignal(@PathVariable Long id) {
        signalService.deleteSignal(id);
    }

    @GetMapping("/{id}/status")
    public SignalResponse getSignalStatus(@PathVariable Long id) {
        return signalService.getSignalStatus(id);
    }
}