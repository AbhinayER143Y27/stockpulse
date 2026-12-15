package org.abhinay.stockpulse;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.StockJpaRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StockpulseApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(StockpulseApplication.class, args);
        StockJpaRepository repo = context.getBean(StockJpaRepository.class);
        repo.save(new Stock(100, "Test Co", 10.0, "TEST"));
        System.out.println(repo.findAll());
    }
}
