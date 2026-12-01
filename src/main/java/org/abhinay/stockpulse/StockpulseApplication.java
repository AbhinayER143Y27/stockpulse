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
        StockRepository re = new StockRepository();
        re.update("INFO", new Stock(1, "New_Infosys", 200.01, "NewINFO") );
        System.out.println(re.findBySymbol("NewINFO").isPresent());
        re.update("NewINFO", new Stock(1, "Infosys", 200.01, "INFO") );
        System.out.println(re.findBySymbol("NewINFO").isPresent() + " Which is false");
    }

}
