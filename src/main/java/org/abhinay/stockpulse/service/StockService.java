// This is the one handling the core business logic
// The rules of the business like the stocks cannot be -ve.
package org.abhinay.stockpulse.service;
import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
