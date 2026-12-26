package org.abhinay.stockpulse.service;

import org.abhinay.stockpulse.model.WatchListItem;
import org.abhinay.stockpulse.repository.WatchListRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class WatchListService {

    private final WatchListRepository watchListRepository;

    public WatchListService(WatchListRepository watchListRepository)
    {
        this.watchListRepository = watchListRepository;
    }

    public List<WatchListItem> getWatchList(String username)
    {
        return watchListRepository.findByUsername(username);
    }

    public Optional<WatchListItem> addToWatchList(String username, String symbol)
    {
        if(watchListRepository.existsByUsernameAndSymbolIgnoreCase(username,symbol))
        {
            return Optional.empty();
        }
        WatchListItem item = new WatchListItem(username, symbol.toUpperCase()); // this uppercase is important as the checking and finding will be easy
        return Optional.of(watchListRepository.save(item));
    }

}
