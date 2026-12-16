//Business between the business logic and the database
package org.abhinay.stockpulse.repository;

import org.abhinay.stockpulse.model.Stock;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// make it hold the data and some function that return the data.
@Repository @Primary
public class FileStockRepository implements StockRepository {
    private final List<Stock> stocks = new ArrayList<>();
    private final Path logFile = Path.of("data", "stocks.log");
    public FileStockRepository()
    {
        loadFromLog();
    }

    @Override
    public List<Stock> findAll()
    {
        return stocks;
    }

    @Override
    public Optional<Stock> findBySymbol(String Symbol)
    {
        return stocks.stream()
                .filter(s -> s.getSymbol().equalsIgnoreCase(Symbol))
                .findFirst();
    }

    @Override
    public Stock save(Stock stock)
    {
        appendToLog("ADD|" + stock.getId() + "|" + stock.getName() + "|" + stock.getPrice() + "|" + stock.getSymbol()); // "|" to make the read part easier.
        stocks.add(stock);
        return stock;
    }

    // <<<<<<<<<<<<<--------------------  AOF ------------------>>>>>>>>>>>>>>>>
    private void appendToLog(String line)
    {
        try
        {
            Files.createDirectories(logFile.getParent());
            Files.writeString(logFile, line + System.lineSeparator(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void loadFromLog()
    {
        if(!Files.exists(logFile))
        {
            return;
        }
        try
        {
            List<String> lines = Files.readAllLines(logFile);
            for(String line : lines)
            {
                String[] parts = line.split("\\|");
                if(parts[0].equals("ADD")) {
                    int id = Integer.parseInt(parts[1]);
                    String name = parts[2];
                    Double price = Double.parseDouble(parts[3]);
                    String symbol = parts[4];
                    stocks.add(new Stock(id, name, price, symbol));
                }
                else if(parts[0].equals("DEL"))
                {
                    stocks.removeIf(s->s.getSymbol().equalsIgnoreCase(parts[1]));
                }
                else if(parts[0].equals("UPDATE"))
                {
                    String symbol = parts[1];
                    int i = 0;
                    while(i < stocks.size())
                    {
                        Stock s = stocks.get(i);
                        if(s.getSymbol().equalsIgnoreCase(symbol)) {
                            stocks.set(i,new Stock(Integer.parseInt(parts[2]),parts[3],Double.parseDouble(parts[4]),parts[5]));
                            break;
                        }
                        else
                        {
                            i++;
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public Optional<Stock> update(String symbol ,Stock newStock)
    {
        int i = 0;
        while(i < stocks.size()) // stock.toArray.length() will convert the whole list into an array at every iteration.
        {
            Stock s = stocks.get(i);
            if(s.getSymbol().equalsIgnoreCase(symbol))
            {
                appendToLog("UPDATE|" + symbol + "|" +newStock.getId() + "|" + newStock.getName() + "|" + newStock.getPrice() + "|" + newStock.getSymbol());
                stocks.set(i,newStock);
                return Optional.of(newStock);
            }
            i++;
        }
        return Optional.empty();
    }

    @Override
    public boolean delete(String symbol)
    {
        int i = 0;
        while(i < stocks.size())
        {
            Stock s = stocks.get(i);
            if(s.getSymbol().equalsIgnoreCase(symbol))
            {
                appendToLog("DEL|" + s.getSymbol());
                stocks.remove(i);
                return true;
            }
            i++;
        }
        return false;
    }
}
