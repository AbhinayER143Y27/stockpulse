package org.abhinay.stockpulse.client;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GlobalQuoteResponse(@JsonProperty("Global Quote") Quote quote) {
}
