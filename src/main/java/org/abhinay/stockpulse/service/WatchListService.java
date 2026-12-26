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

}
