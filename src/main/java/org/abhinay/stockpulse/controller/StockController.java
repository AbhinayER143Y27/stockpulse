//entry point for the incoming web requests, it has its own little logic
package org.abhinay.stockpulse.controller;

import jakarta.validation.Valid;
import org.abhinay.stockpulse.client.AlphaVantageClient;
import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.service.StockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class StockController {
    private final StockService service;
    private final AlphaVantageClient alphaVantageClient;

    public StockController(StockService service, AlphaVantageClient alphaVantageClient)
    {
        this.service = service;
        this.alphaVantageClient = alphaVantageClient;
    }

//    @GetMapping("/{symbol}/quote")
//    public double quote(@PathVariable("symbol") String symbol)
//    {
//        return alphaVantageClient.getPrice(symbol);
//    }

    @GetMapping
    public List<Stock> getAll()
    {
        return service.getAllStocks();
    }

    @GetMapping("/{symbol}")
    public ResponseEntity<Stock> getOne (@PathVariable("symbol") String Symbol)
    {
        return service.getStock(Symbol)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Stock> addStock (@Valid @RequestBody Stock stock) //@valid is to check the object against its rules before running the method.
    {
        return service.addStock(stock)
                .map(saved -> ResponseEntity.status(HttpStatus.CREATED).body(saved))
                .orElse(ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    @PutMapping("/{symbol}")
    public ResponseEntity<Stock> update (@PathVariable String symbol,@Valid @RequestBody Stock newStock)
    {
        return service.updateStock(symbol, newStock)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{symbol}")
    public ResponseEntity<Void> delete(@PathVariable String symbol)
    {
        if(service.deleteStock(symbol))
        {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
