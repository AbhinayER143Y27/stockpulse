//Business between the business logic and the database
package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.service.StockService;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// make it hold the data and some function that return the data.
@Repository
public class StockRepository {
    private final List<Stock> stocks = new ArrayList<>();

    public StockRepository()
    {
        stocks.add(new Stock(1, "Infosys", 200.01, "INFO"));
        stocks.add(new Stock(2, "Infosys", 1500.25, "INFY"));
        stocks.add(new Stock(3, "Reliance Industries", 2900.75, "RELIANCE"));
    }

    public List<Stock> findAll()
    {
        return stocks;
    }

    public Optional<Stock> findBySymbol(String Symbol)
    {
        return stocks.stream()
                .filter(s -> s.getSymbol().equalsIgnoreCase(Symbol))
                .findFirst();
    }

    public Stock save(Stock stock)
    {
        stocks.add(stock);
        return stock;
    }
}
