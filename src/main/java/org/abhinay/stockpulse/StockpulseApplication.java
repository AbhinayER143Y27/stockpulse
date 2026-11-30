package org.abhinay.stockpulse;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.StockRepository;
import org.abhinay.stockpulse.service.StockService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockpulseApplication {

    public static void main(String[] args) {

        SpringApplication.run(StockpulseApplication.class, args);
        StockService re = new StockService(new StockRepository());
        re.addStock(new Stock(123, "HDFC", 123.22,"HDFC"));
        System.out.println(re.getAllStocks().size());
    }

}
