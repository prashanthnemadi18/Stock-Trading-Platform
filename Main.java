import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StockMarket market = new StockMarket();  // ✅ FIXED
        User user = new User("Prashanth", 10000);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== STOCK TRADING MENU ====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    market.displayMarket();
                    break;
                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();
                    if (market.getStocks().containsKey(buySymbol)) {
                        user.buyStock(market.getStocks().get(buySymbol), buyQty);
                    } else {
                        System.out.println("❌ Stock not found");
                    }
                    break;
                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();
                    if (market.getStocks().containsKey(sellSymbol)) {
                        user.sellStock(market.getStocks().get(sellSymbol), sellQty);
                    } else {
                        System.out.println("❌ Stock not found");
                    }
                    break;
                case 4:
                    user.getPortfolio().display();
                    System.out.println("💰 Balance: $" + user.getBalance());
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}
