package org.abhinay.stockpulse.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class AlphaVantageClient {

    private final String apiKey; // now need for the base url as that is being handled in the RestClinet.create(baseUrl)
    private final RestClient restClient;


    public AlphaVantageClient(@Value("${alphavantage.api-key}") String apiKey, @Value("${alphavantage.base-url}") String baseUrl) {
        this.apiKey = apiKey;
        this.restClient = RestClient.create(baseUrl); // this builds the bse url once and then there is no need for that or calling that again and again
    }

    public String getQuote(String symbol) {
        return restClient.get()
                .uri("/query?function=GLOBAL_QUOTE&symbol={symbol}&apikey={Key}", symbol, apiKey)
                .retrieve()
                .body(String.class);
    }

    @Cacheable(value = "price", key = "#p0")
    public double getPrice(String symbol)
    {
        GlobalQuoteResponse response = restClient.get()
                .uri("/query?function=GLOBAL_QUOTE&symbol={symbol}&apikey={Key}", symbol, apiKey)
                .retrieve()
                .body(GlobalQuoteResponse.class);

        if(response == null || response.quote() == null)
        {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "No Price for " + symbol);
        }

        return response.quote().price();
    }
}