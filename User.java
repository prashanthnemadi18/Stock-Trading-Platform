public class User {
    private String name;
    private double balance;
    private Portfolio portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio();
    }

    public double getBalance() {
        return balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.getPrice() * quantity;
        if (balance >= cost) {
            balance -= cost;
            portfolio.addStock(stock, quantity);
            System.out.println("✅ Bought " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("❌ Not enough balance");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        portfolio.removeStock(stock, quantity);
        balance += stock.getPrice() * quantity;
        System.out.println("✅ Sold " + quantity + " shares of " + stock.getSymbol());
    }
}
