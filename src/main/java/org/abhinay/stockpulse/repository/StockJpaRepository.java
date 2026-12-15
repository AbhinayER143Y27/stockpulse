package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockJpaRepository extends JpaRepository<Stock, Integer> {
}
