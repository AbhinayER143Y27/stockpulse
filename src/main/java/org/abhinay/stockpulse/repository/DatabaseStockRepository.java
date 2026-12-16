package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.Stock;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository @Primary
public class DatabaseStockRepository implements StockRepository{

    private final StockJpaRepository jpa;

    public DatabaseStockRepository(StockJpaRepository jpa)
    {
        this.jpa = jpa;
    }

    @Override
    public List<Stock> findAll() {
        return jpa.findAll();
    }

    @Override
    public Optional<Stock> findBySymbol(String Symbol) {
        return jpa.findBySymbolIgnoreCase(Symbol);
    }

    @Override
    public Stock save(Stock stock) {
        return jpa.save(stock);
    }

    @Override
    public Optional<Stock> update(String symbol, Stock newStock) {
        Optional<Stock> stock = jpa.findBySymbolIgnoreCase(symbol);
        if(stock.isPresent())
        {
            jpa.delete(stock.get());
            jpa.save(newStock);
            return Optional.of(newStock);
        }
        return Optional.empty();
    }

    @Override
    public boolean delete(String symbol) {
        Optional<Stock> stock = jpa.findBySymbolIgnoreCase(symbol);
        if(stock.isPresent())
        {
            jpa.delete(stock.get());
            return true;
        }
        return false;
    }
}
