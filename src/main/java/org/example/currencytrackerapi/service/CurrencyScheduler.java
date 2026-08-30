package org.example.currencytrackerapi.service;

import org.example.currencytrackerapi.model.CurrencyAlert;
import org.example.currencytrackerapi.repository.CurrencyAlertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.List;

@Component
public class CurrencyScheduler {

    @Autowired
    private ExchangeRateService exchangeRateService;

    @Autowired
    private CurrencyAlertRepository alertRepository;

    // Executa a cada 10 segundos ou 10000 milissegundos
    @Scheduled(fixedRate = 10000)
    public void checkCurrencyRates() {
        Double currentRate = exchangeRateService.getUSDToBRLRate();
        System.out.println("[SCHEDULER] Current USD rate: R$ " + currentRate);

        if (currentRate == 0.0) return;

        // Busca alertas pendentes
        List<CurrencyAlert> pendingAlerts = alertRepository.findByIsTriggeredFalse();

        for (CurrencyAlert alert : pendingAlerts) {
            // Se a cotacao atual antigiu ou superou o preco alvo
            if (BigDecimal.valueOf(currentRate).compareTo(alert.getTargetPrice()) >= 0) {
                alert.setIsTriggered(true);
                alertRepository.save(alert);

                System.out.println("Alert TRIGGERED for user " + alert.getUserEmail() +
                        " | Target " + alert.getTargetPrice() +
                        " | Current Rate: " + currentRate);
            }
        }

    }
}
