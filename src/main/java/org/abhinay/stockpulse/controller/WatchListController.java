package org.abhinay.stockpulse.controller;

import org.abhinay.stockpulse.model.WatchListItem;
import org.abhinay.stockpulse.service.WatchListService;
import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationTrustResolverImpl;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/watchlist")
public class WatchListController {

    private final WatchListService watchListService;

    public WatchListController(WatchListService watchListService) {
        this.watchListService = watchListService;
    }

    @GetMapping
    public ResponseEntity<List<WatchListItem>> getWatchList(Authentication authentication)
    {
        return ResponseEntity.ok(watchListService.getWatchList(authentication.getName()));
    }

    @PostMapping("/{symbol}")
    public ResponseEntity<WatchListItem> addToWatchList(@PathVariable("symbol") String symbol, Authentication authentication)
    {
        Optional<WatchListItem> added = watchListService.addToWatchList(authentication.getName(), symbol);
        if(added.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(added.get());
    }

    @DeleteMapping("/{symbol}")
    public ResponseEntity<Void> removeFromWatchList(@PathVariable("symbol") String symbol, Authentication authentication)
    {
        boolean removed = watchListService.removeFromWatchList(authentication.getName(), symbol);
        if(removed)
        {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
