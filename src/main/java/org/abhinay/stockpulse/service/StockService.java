// This is the one handling the core business logic
// The rules of the business like the stocks cannot be -ve.
package org.abhinay.stockpulse.service;
import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.FileStockRepository;
import org.abhinay.stockpulse.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockService {

    private final StockRepository repository;

    public StockService(StockRepository repository) // construction injection
    {
        this.repository = repository;
    }

    public List<Stock> getAllStocks()
    {
        return repository.findAll();
    }

    public Optional<Stock> getStock(String Symbol)
    {
        return repository.findBySymbol(Symbol);
    }

    public Optional<Stock> addStock(Stock stock)
    {
        String sys = stock.getSymbol();
        Optional<Stock> x = repository.findBySymbol(sys);
        if(x.isPresent())
        {
            return Optional.empty();
        }
        else {
            return Optional.of(repository.save(stock));
        }
    }

    public Optional<Stock> updateStock(String symbol, Stock newStock)
    {
        return repository.update(symbol, newStock);
    }

    public boolean deleteStock(String symbol)
    {
        return repository.delete(symbol);
    }
}
