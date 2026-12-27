package org.abhinay.stockpulse.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AlphaVantageClient {

    private final String apiKey;
    private final String baseUrl;


    public AlphaVantageClient(@Value("${alphavantage.api-key}") String apiKey, @Value("${alphavantage.base-url}") String baseUrl)
    {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;

        System.out.println(baseUrl);
        System.out.println(apiKey.length());
    }
}
