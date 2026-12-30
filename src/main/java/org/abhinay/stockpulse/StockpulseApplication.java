package org.abhinay.stockpulse;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableCaching
@EnableScheduling
@SpringBootApplication
public class StockpulseApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(StockpulseApplication.class, args);
    }
}
