package org.example.currencytrackerapi.service;

import org.example.currencytrackerapi.model.CurrencyAlert;
import org.example.currencytrackerapi.repository.CurrencyAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyAlertService {
    @Autowired
    private CurrencyAlertRepository alertRepository;

    // Salva um novo alerta no database
    public CurrencyAlert createAlert(CurrencyAlert alert) {
        alert.setIsTriggered(false); // Todo novo alerta comeca nao disparado
        return alertRepository.save(alert);
    }

    // Busca todos os alertas cadastrados
    public List<CurrencyAlert> getAllAlerts() {
        return alertRepository.findAll();
    }

    // Busca apenas os alertas pendentes de verificacao
    public List<CurrencyAlert> getPendingAlerts() {
        return alertRepository.findByIsTriggeredFalse();
    }
}
