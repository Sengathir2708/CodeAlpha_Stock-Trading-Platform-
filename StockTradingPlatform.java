package code_alpha;

import java.util.*;
import java.io.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
class Transaction {
    String type;
    String stockName;
    int quantity;
    double price;

    Transaction(String type, String stockName, int quantity, double price) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
    }
}

class User {
    double balance;
    HashMap<String, Integer> portfolio;
    ArrayList<Transaction> history;

    User(double balance) {
        this.balance = balance;
        portfolio = new HashMap<>();
        history = new ArrayList<>();
    }
}

public class StockTradingPlatform {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("INFY", 1500));
        market.add(new Stock("WIPRO", 450));

        User user = new User(10000);

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Save Portfolio");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewMarket(market);
                    break;

                case 2:
                    buyStock(user, market);
                    break;

                case 3:
                    sellStock(user, market);
                    break;

                case 4:
                    viewPortfolio(user);
                    break;

                case 5:
                    viewHistory(user);
                    break;

                case 6:
                    saveToFile(user);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
    static void viewMarket(ArrayList<Stock> market) {
        System.out.println("\n--- Market Data ---");
        for (Stock s : market) {
            System.out.println(s.name + " : ₹" + s.price);
        }
    }

    static void buyStock(User user, ArrayList<Stock> market) {
        System.out.print("Enter stock name: ");
        String name = sc.next().toUpperCase();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        for (Stock s : market) {
            if (s.name.equals(name)) {
                double cost = s.price * qty;

                if (user.balance >= cost) {
                    user.balance -= cost;
                    user.portfolio.put(name,
                            user.portfolio.getOrDefault(name, 0) + qty);

                    user.history.add(new Transaction("BUY", name, qty, s.price));

                    System.out.println(" Bought successfully!");
                } else {
                    System.out.println("Insufficient balance!");
                }
                return;
            }
        }
        System.out.println("Stock not found!");
    }

    static void sellStock(User user, ArrayList<Stock> market) {
        System.out.print("Enter stock name: ");
        String name = sc.next().toUpperCase();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (!user.portfolio.containsKey(name) || user.portfolio.get(name) < qty) {
            System.out.println("❌ Not enough stocks!");
            return;
        }

        for (Stock s : market) {
            if (s.name.equals(name)) {
                double revenue = s.price * qty;
                user.balance += revenue;

                user.portfolio.put(name, user.portfolio.get(name) - qty);

                user.history.add(new Transaction("SELL", name, qty, s.price));

                System.out.println("✅ Sold successfully!");
                return;
            }
        }
    }

    static void viewPortfolio(User user) {
        System.out.println("\n--- Portfolio ---");
        System.out.println("Balance: ₹" + user.balance);

        if (user.portfolio.isEmpty()) {
            System.out.println("No stocks owned.");
            return;
        }

        for (String stock : user.portfolio.keySet()) {
            System.out.println(stock + " : " + user.portfolio.get(stock));
        }
    }

    static void viewHistory(User user) {
        System.out.println("\n--- Transaction History ---");

        for (Transaction t : user.history) {
            System.out.println(t.type + " | " + t.stockName +
                    " | Qty: " + t.quantity +
                    " | Price: ₹" + t.price);
        }
    }
    static void saveToFile(User user) {
        try {
            FileWriter fw = new FileWriter("portfolio.txt");

            fw.write("Balance: " + user.balance + "\n");
            fw.write("Portfolio:\n");

            for (String stock : user.portfolio.keySet()) {
                fw.write(stock + " : " + user.portfolio.get(stock) + "\n");
            }

            fw.write("\nTransactions:\n");
            for (Transaction t : user.history) {
                fw.write(t.type + " " + t.stockName + " " +
                        t.quantity + " " + t.price + "\n");
            }

            fw.close();
            System.out.println("Portfolio saved to file!");

        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }
}