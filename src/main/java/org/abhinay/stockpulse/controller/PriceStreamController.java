package org.abhinay.stockpulse.controller;

import org.abhinay.stockpulse.repository.WatchListRepository;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class PriceStreamController {

    private final Map<SseEmitter, String> emitters = new ConcurrentHashMap<>();
    private final WatchListRepository watchListRepository;

    public PriceStreamController(WatchListRepository watchListRepository)
    {
        this.watchListRepository = watchListRepository;
    }

    @GetMapping(value = "/prices/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter sseEmitter(Authentication auth)
    {
        SseEmitter emitter = new SseEmitter(0L);
        emitters.put(emitter, auth.getName());
        emitter.onCompletion(()->emitters.remove(emitter));
        emitter.onTimeout(()->emitters.remove(emitter));
        emitter.onError(e->emitters.remove(emitter));
        return emitter;
    }

    public void SendPrice(String symbol, double price)
    {
        emitters.forEach((emitter, username)->{
            if(!watchListRepository.existsByUsernameAndSymbolIgnoreCase(username, symbol))
            {
                return;
            }
            try
            {
                emitter.send(new PriceUpdate(symbol, price), MediaType.APPLICATION_JSON);
            } catch (IOException | IllegalStateException e) {
                emitters.remove(emitter);
            }
        });
    }
}
