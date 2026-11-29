package org.abhinay.stockpulse;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.StockRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockpulseApplication {

    public static void main(String[] args) {

        SpringApplication.run(StockpulseApplication.class, args);
        StockRepository repository = new StockRepository();
        System.out.println(repository.findAll().size());
    }

}
