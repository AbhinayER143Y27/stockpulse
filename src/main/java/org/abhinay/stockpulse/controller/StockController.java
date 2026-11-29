//entry point for the incoming web requests, it has its own little logic
package org.abhinay.stockpulse.controller;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.service.StockService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {
    private final StockService service;

    public StockController(StockService service)
    {
        this.service = service;
    }

    @GetMapping
    public List<Stock> getAll()
    {
        return service.getAllStocks();
    }


}
