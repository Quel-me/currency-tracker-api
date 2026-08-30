package org.example.currencytrackerapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "tb_currency_alert")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class CurrencyAlert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String currencyPair; // Ex: "USD-BRL"
    private BigDecimal targetPrice; // Ex: 5.50
    private String userEmail;
    private Boolean isTriggered;
}
