public class Transaction {
    private Stock stock;
    private int quantity;
    private String type; // BUY or SELL

    public Transaction(Stock stock, int quantity, String type) {
        this.stock = stock;
        this.quantity = quantity;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }
}
