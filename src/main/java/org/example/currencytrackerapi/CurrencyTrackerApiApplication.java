package org.example.currencytrackerapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@SpringBootApplication
@EnableScheduling // Habilita tarefas agendadas no projeto
public class CurrencyTrackerApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CurrencyTrackerApiApplication.class, args);
    }

}


