package org.abhinay.stockpulse.controller;

import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
public class PriceStreamController {

    private final List<SseEmitter> emitters = new CopyOnWriteArrayList<>();

    @GetMapping(value = "/prices/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter sseEmitter()
    {
        SseEmitter emitter = new SseEmitter(0L);
        emitters.add(emitter);
        emitter.onCompletion(()->emitters.remove(emitter));
        emitter.onTimeout(()->emitters.remove(emitter));
        emitter.onError(e->emitters.remove(emitter));
        return emitter;
    }

    @Scheduled(fixedRate = 2000)
    public void sendTime()
    {
        for(SseEmitter emitter : emitters)
        {
            try
            {
                emitter.send(LocalTime.now().toString());
            }catch (IOException | IllegalStateException e)
            {
                emitters.remove(emitter);
            }
        }
    }
}
