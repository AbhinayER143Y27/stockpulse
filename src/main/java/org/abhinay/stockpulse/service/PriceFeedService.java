package org.abhinay.stockpulse.service;

import org.abhinay.stockpulse.client.AlphaVantageClient;
import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.StockRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceFeedService {
    private final StockRepository stockRepository;
    private final AlphaVantageClient alphaVantageClient;

    public PriceFeedService(StockRepository stockRepository, AlphaVantageClient alphaVantageClient)
    {
        this.stockRepository = stockRepository;
        this.alphaVantageClient = alphaVantageClient;
    }

    @Scheduled(fixedDelay = 5000) // 21600000
    public void updatePrices()
    {
        List<Stock> stocks = stockRepository.findAll();
        for(Stock s: stocks) {
            try
            {
                double price = alphaVantageClient.getPrice(s.getSymbol() + ".BSE");
                s.setPrice(price);
                stockRepository.save(s);
                System.out.println(s.getSymbol() + " " + price);
            } catch (Exception e) {
                System.out.println(s.getSymbol() + " failed: " + e.getMessage());
            }
            try
            {
                Thread.sleep(1500);
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
