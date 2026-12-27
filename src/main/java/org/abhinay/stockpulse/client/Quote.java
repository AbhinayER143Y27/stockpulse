package org.abhinay.stockpulse.client;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Quote(@JsonProperty("05. price") double price) {

}
