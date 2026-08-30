package org.example.currencytrackerapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ExchangeRateService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Double getUSDToBRLRate() {
        String url = "https://economia.awesomeapi.com.br/json/last/USD-BRL";

        // Faz a requisicao HTTP GET para a API externa
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        if (response != null && response.containsKey("USDBRL")) {
            Map<String, String> usdData = (Map<String, String>)  response.get("USDBRL");
            return Double.parseDouble(usdData.get("bid"));
        } 
        return 0.0;
    }

}
