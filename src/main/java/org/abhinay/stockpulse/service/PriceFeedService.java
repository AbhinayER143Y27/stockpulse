package org.abhinay.stockpulse.service;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.StockRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class PriceFeedService {
    private final StockRepository stockRepository;

    public PriceFeedService(StockRepository stockRepository)
    {
        this.stockRepository = stockRepository;
    }

    @Scheduled(fixedDelay = 5000)
    public void updatePrices()
    {
        System.out.println("Time : " + LocalTime.now());
        List<Stock> stock = stockRepository.findAll();
        for(Stock s: stock) {
            System.out.println(s.getSymbol() + "  " + s.getName() + " " + s.getPrice());
        }
    }
}
