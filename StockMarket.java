import java.util.HashMap;
import java.util.Map;

public class StockMarket {
    private Map<String, Stock> stocks;

    public StockMarket() {
        stocks = new HashMap<>();
        stocks.put("AAPL", new Stock("AAPL", 150));
        stocks.put("TSLA", new Stock("TSLA", 250));
        stocks.put("GOOG", new Stock("GOOG", 2800));
    }

    public Map<String, Stock> getStocks() {
        return stocks;
    }

    public void displayMarket() {
        System.out.println("\n📈 Market Data:");
        for (Stock stock : stocks.values()) {
            System.out.println(stock.getSymbol() + ": $" + stock.getPrice());
        }
    }
}
