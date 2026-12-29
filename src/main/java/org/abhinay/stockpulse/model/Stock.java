package org.abhinay.stockpulse.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class Stock {
    @Id
    private int id;
    private String name;
    @Positive(message = "price must be greater than zero")
    private double price;
    @NotBlank(message = "symbol must not be blank")
    private String symbol;

    public Stock(int id, String name, double price, String symbol) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.symbol = symbol;
    }

    protected Stock(){}

    //Spring converts the getter into JSON
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
