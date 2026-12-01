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

    public Optional<Stock> update(String symbol ,Stock newStock)
    {
        int i = 0;
        while(i < stocks.size()) // stock.toArray.length() will convert the whole list into an array at every iteration.
        {
            Stock s = stocks.get(i);
            if(s.getSymbol().equalsIgnoreCase(symbol))
            {
                stocks.set(i,newStock);
                return Optional.of(newStock);
            }
            i++;
        }
        return Optional.empty();
    }

    public boolean delete(String symbol)
    {
        int i = 0;
        while(i < stocks.size())
        {
            Stock s = stocks.get(i);
            if(s.getSymbol().equalsIgnoreCase(symbol))
            {
                stocks.remove(i);
                return true;
            }
            i++;
        }
        return false;
    }
}
