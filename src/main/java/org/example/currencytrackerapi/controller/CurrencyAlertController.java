package org.example.currencytrackerapi.controller;

import org.apache.coyote.Response;
import org.example.currencytrackerapi.model.CurrencyAlert;
import org.example.currencytrackerapi.service.CurrencyAlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class CurrencyAlertController {

    @Autowired
    private CurrencyAlertService alertService;

    // Endpoint para criar um alerta
    @PostMapping
    public ResponseEntity<CurrencyAlert> createAlert(@RequestBody CurrencyAlert alert) {
        CurrencyAlert createdAlert = alertService.createAlert(alert);
        return ResponseEntity.ok(createdAlert);
    }

    // Endpoint para listar todos os alertas
    @GetMapping
    public ResponseEntity<List<CurrencyAlert>> getAllAlerts() {
    List<CurrencyAlert> alerts = alertService.getAllAlerts();
    return ResponseEntity.ok(alerts);
    }

}
