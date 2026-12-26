package org.abhinay.stockpulse.service;

import org.abhinay.stockpulse.model.Stock;
import org.abhinay.stockpulse.model.WatchListItem;
import org.abhinay.stockpulse.repository.WatchListRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class WatchListService {

    private final WatchListRepository watchListRepository;
    private final StockService stockService;

    public WatchListService(WatchListRepository watchListRepository, StockService stockService)
    {
        this.watchListRepository = watchListRepository;
        this.stockService = stockService;
    }

    public List<WatchListItem> getWatchList(String username)
    {
        return watchListRepository.findByUsername(username);
    }

    public Optional<WatchListItem> addToWatchList(String username, String symbol)
    {
        Optional<Stock> stock = stockService.getStock(symbol);
        if(stock.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Stock not Found....");
        }
        if(watchListRepository.existsByUsernameAndSymbolIgnoreCase(username,symbol))
        {
            return Optional.empty();
        }
        WatchListItem item = new WatchListItem(username, symbol.toUpperCase()); // this uppercase is important as the checking and finding will be easy
            return Optional.of(watchListRepository.save(item));
    }

    public boolean removeFromWatchList(String username, String symbol)
    {
        Optional<WatchListItem> found = watchListRepository.findByUsernameAndSymbolIgnoreCase(username, symbol);
        if(found.isEmpty())return false;
        watchListRepository.delete(found.get());
        return true;
    }
}
