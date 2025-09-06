import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private Map<String, Integer> holdings;

    public Portfolio() {
        holdings = new HashMap<>();
    }

    public void addStock(Stock stock, int quantity) {
        holdings.put(stock.getSymbol(), holdings.getOrDefault(stock.getSymbol(), 0) + quantity);
    }

    public void removeStock(Stock stock, int quantity) {
        if (holdings.containsKey(stock.getSymbol())) {
            int currentQty = holdings.get(stock.getSymbol());
            if (currentQty >= quantity) {
                holdings.put(stock.getSymbol(), currentQty - quantity);
                if (holdings.get(stock.getSymbol()) == 0) {
                    holdings.remove(stock.getSymbol());
                }
            }
        }
    }

    public void display() {
        System.out.println("\n📊 Portfolio:");
        if (holdings.isEmpty()) {
            System.out.println("No stocks in portfolio.");
        } else {
            for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue() + " shares");
            }
        }
    }
}
