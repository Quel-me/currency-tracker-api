package org.example.currencytrackerapi.repository;

import org.example.currencytrackerapi.model.CurrencyAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CurrencyAlertRepository extends JpaRepository<CurrencyAlert, Long> {
    // Metodo customizado que o Spring Data JPA implementa automaticamente
    List<CurrencyAlert> findByIsTriggeredFalse();
}