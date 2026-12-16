package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StockJpaRepository extends JpaRepository<Stock, Integer> {
    Optional<Stock> findBySymbolIgnoreCase(String symbol);

}
