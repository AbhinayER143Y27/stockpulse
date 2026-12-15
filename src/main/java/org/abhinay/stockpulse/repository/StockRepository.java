package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.Stock;
import java.util.List;
import java.util.Optional;

public interface StockRepository {
    List<Stock> findAll();
    Optional<Stock> findBySymbol(String Symbol);
    Stock save(Stock stock);
    Optional<Stock> update(String symbol, Stock newStock);
    boolean delete(String symbol);

}
