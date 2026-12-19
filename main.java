
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.IOException;


// 1. STOCK CLASS
class Stock {

    String name;
    String symbol;
    double price;
}


// 2. TRANSACTION CLASS
class Transaction {

    String type;
    String stockName;
    String symbol;
    int quantity;
    double price;
    double total;
}


// 3. PORTFOLIO CLASS
class Portfolio {

    ArrayList<Stock> stocks = new ArrayList<>();
    ArrayList<Integer> quantities = new ArrayList<>();


    // Add stock to portfolio
    void addStock(Stock stock, int quantity) {

        for (int i = 0; i < stocks.size(); i++) {

            if (stocks.get(i).symbol.equals(stock.symbol)) {

                int oldQuantity = quantities.get(i);

                quantities.set(i, oldQuantity + quantity);

                return;
            }
        }

        stocks.add(stock);
        quantities.add(quantity);
    }


    // Remove sold stock quantity
    void sellStock(int index, int quantity) {

        int oldQuantity = quantities.get(index);

        int newQuantity = oldQuantity - quantity;

        if (newQuantity == 0) {

            stocks.remove(index);
            quantities.remove(index);

        } else {

            quantities.set(index, newQuantity);
        }
    }


    // Display portfolio
    void displayPortfolio() {

        System.out.println("\n===== MY PORTFOLIO =====");

        if (stocks.size() == 0) {

            System.out.println("No Stocks Purchased");

            return;
        }

        for (int i = 0; i < stocks.size(); i++) {

            Stock s = stocks.get(i);

            int quantity = quantities.get(i);

            System.out.println("Stock: " + s.name);

            System.out.println("Symbol: " + s.symbol);

            System.out.println("Quantity: " + quantity);

            System.out.println("Price: Rs." + s.price);

            System.out.println("Value: Rs." + (s.price * quantity));

            System.out.println("----------------------");
        }
    }


    // Calculate portfolio value
    double calculatePortfolioValue() {

        double totalValue = 0;

        for (int i = 0; i < stocks.size(); i++) {

            double value =
                stocks.get(i).price * quantities.get(i);

            totalValue = totalValue + value;
        }

        return totalValue;
    }
}


// 4. USER CLASS
class User {

    String name;

    double balance;

    Portfolio portfolio = new Portfolio();

    ArrayList<Transaction> history = new ArrayList<>();


    // Add transaction
    void addTransaction(
        String type, Stock stock, int quantity, double total) {

        Transaction t = new Transaction();

        t.type = type;

        t.stockName = stock.name;

        t.symbol = stock.symbol;

        t.quantity = quantity;

        t.price = stock.price;

        t.total = total;

        history.add(t);
    }


    // BUY STOCK OPERATION
    void buyStock(ArrayList<Stock> stocks, Scanner sc) {

        System.out.println("\n===== AVAILABLE STOCKS =====");

        for (int i = 0; i < stocks.size(); i++) {

            Stock s = stocks.get(i);

            System.out.println(
                (i + 1) + ". " + s.name + " - Rs." + s.price);
        }

        System.out.print("\nEnter Stock Number: ");

        int choice = sc.nextInt();

        if (choice < 1 || choice > stocks.size()) {

            System.out.println("Invalid Stock Number");

            return;
        }

        Stock selected = stocks.get(choice - 1);

        System.out.print("Enter Quantity: ");

        int quantity = sc.nextInt();

        if (quantity <= 0) {

            System.out.println("Invalid Quantity");

            return;
        }

        double total = selected.price * quantity;

        System.out.println("\n===== PURCHASE DETAILS =====");

        System.out.println("Stock: " + selected.name);

        System.out.println("Price: Rs." + selected.price);

        System.out.println("Quantity: " + quantity);

        System.out.println("Total Cost: Rs." + total);


        if (balance >= total) {

            balance = balance - total;

            portfolio.addStock(selected, quantity);

            addTransaction("BUY", selected, quantity, total);

            System.out.println("\nStock Purchased Successfully!");

            System.out.println("Remaining Balance: Rs." + balance);

        } else {

            System.out.println("\nInsufficient Balance!");

            System.out.println("Available Balance: Rs." + balance);
        }
    }


    // SELL STOCK OPERATION
    void sellStock(Scanner sc) {

        System.out.println("\n===== SELL STOCKS =====");

        if (portfolio.stocks.size() == 0) {

            System.out.println("No Stocks Available to Sell");

            return;
        }

        portfolio.displayPortfolio();

        System.out.print("\nEnter Stock Number: ");

        int choice = sc.nextInt();

        if (choice < 1 || choice > portfolio.stocks.size()) {

            System.out.println("Invalid Stock Number");

            return;
        }

        int index = choice - 1;

        Stock selected = portfolio.stocks.get(index);

        int available = portfolio.quantities.get(index);

        System.out.print("Enter Quantity to Sell: ");

        int quantity = sc.nextInt();

        if (quantity <= 0 || quantity > available) {

            System.out.println("Invalid Quantity");

            return;
        }

        double total = selected.price * quantity;

        portfolio.sellStock(index, quantity);

        balance = balance + total;

        addTransaction("SELL", selected, quantity, total);

        System.out.println("\nStock Sold Successfully!");

        System.out.println("Money Received: Rs." + total);

        System.out.println("Available Balance: Rs." + balance);
    }


    // DISPLAY TRANSACTION HISTORY
    void displayHistory() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (history.size() == 0) {

            System.out.println("No Transactions Found");

            return;
        }

        for (int i = 0; i < history.size(); i++) {

            Transaction t = history.get(i);

            System.out.println("Type: " + t.type);

            System.out.println("Stock: " + t.stockName);

            System.out.println("Quantity: " + t.quantity);

            System.out.println("Price: Rs." + t.price);

            System.out.println("Total: Rs." + t.total);

            System.out.println("----------------------");
        }
    }


    // PORTFOLIO PERFORMANCE
    void displayPerformance() {

        double totalBuy = 0;

        double totalSell = 0;

        for (int i = 0; i < history.size(); i++) {

            Transaction t = history.get(i);

            if (t.type.equals("BUY")) {

                totalBuy = totalBuy + t.total;

            } else if (t.type.equals("SELL")) {

                totalSell = totalSell + t.total;
            }
        }

        double currentValue =
            portfolio.calculatePortfolioValue();

        double gainLoss =
            totalSell + currentValue - totalBuy;

        System.out.println("\n===== PORTFOLIO PERFORMANCE =====");

        System.out.println("Total Buy: Rs." + totalBuy);

        System.out.println("Total Sell: Rs." + totalSell);

        System.out.println("Current Portfolio Value: Rs." + currentValue);

        System.out.println("Overall Gain/Loss: Rs." + gainLoss);
    }


    // SAVE DATA TO FILE
    void saveData() {

        try {

            PrintWriter pw =
                new PrintWriter(new FileWriter("stockdata.txt"));

            // Save balance
            pw.println("BALANCE|" + balance);


            // Save portfolio
            for (int i = 0; i < portfolio.stocks.size(); i++) {

                Stock s = portfolio.stocks.get(i);

                int quantity = portfolio.quantities.get(i);

                pw.println(
                    "STOCK|" + s.symbol + "|" + quantity);
            }


            // Save transaction history
            for (int i = 0; i < history.size(); i++) {

                Transaction t = history.get(i);

                pw.println(
                    "TX|" + t.type + "|" +
                    t.symbol + "|" +
                    t.quantity + "|" +
                    t.price + "|" +
                    t.total
                );
            }

            pw.close();

            System.out.println("Data Saved Successfully!");

        } catch (IOException e) {

            System.out.println("Error While Saving Data!");
        }
    }


    // LOAD DATA FROM FILE
    void loadData(ArrayList<Stock> marketStocks) {

        try {

            BufferedReader br =
                new BufferedReader(new FileReader("stockdata.txt"));


            portfolio.stocks.clear();

            portfolio.quantities.clear();

            history.clear();

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split("\\|");


                // Load balance
                if (data[0].equals("BALANCE")) {

                    balance = Double.parseDouble(data[1]);
                }


                // Load portfolio
                else if (data[0].equals("STOCK")) {

                    String symbol = data[1];

                    int quantity = Integer.parseInt(data[2]);

                    for (int i = 0; i < marketStocks.size(); i++) {

                        Stock s = marketStocks.get(i);

                        if (s.symbol.equals(symbol)) {

                            portfolio.addStock(s, quantity);

                            break;
                        }
                    }
                }


                // Load transaction history
                else if (data[0].equals("TX")) {

                    Transaction t = new Transaction();

                    t.type = data[1];

                    t.symbol = data[2];

                    t.quantity = Integer.parseInt(data[3]);

                    t.price = Double.parseDouble(data[4]);

                    t.total = Double.parseDouble(data[5]);


                    for (int i = 0; i < marketStocks.size(); i++) {

                        Stock s = marketStocks.get(i);

                        if (s.symbol.equals(t.symbol)) {

                            t.stockName = s.name;

                            break;
                        }
                    }

                    history.add(t);
                }
            }

            br.close();

            System.out.println("Previous Data Loaded Successfully!");

        } catch (IOException e) {

            System.out.println("No Previous Data Found. Starting Fresh!");

        } catch (NumberFormatException e) {

            System.out.println("Saved Data Format Is Invalid!");
        }
    }
}


// 5. MAIN CLASS
public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        // CREATE STOCK LIST
        ArrayList<Stock> stocks = new ArrayList<>();


        Stock s1 = new Stock();

        s1.name = "ABC Company";

        s1.symbol = "ABC";

        s1.price = 100;

        stocks.add(s1);


        Stock s2 = new Stock();

        s2.name = "XYZ Company";

        s2.symbol = "XYZ";

        s2.price = 200;

        stocks.add(s2);


        Stock s3 = new Stock();

        s3.name = "PQR Company";

        s3.symbol = "PQR";

        s3.price = 150;

        stocks.add(s3);


        // CREATE USER
        User user1 = new User();

        user1.name = "Sangeetha";

        user1.balance = 188829;


        // LOAD PREVIOUS DATA
        user1.loadData(stocks);


        boolean running = true;


        // MENU LOOP
        while (running) {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("User Name: " + user1.name);

            System.out.println("Virtual Balance: Rs." + user1.balance);

            System.out.println("\n1. View Market Data");

            System.out.println("2. Buy Stocks");

            System.out.println("3. Sell Stocks");

            System.out.println("4. View My Portfolio");

            System.out.println("5. View Transaction History");

            System.out.println("6. View Portfolio Performance");

            System.out.println("7. Exit");


            System.out.print("\nEnter Your Choice: ");

            int choice = sc.nextInt();


            switch (choice) {

                case 1:

                    System.out.println("\n===== MARKET DATA =====");

                    for (int i = 0; i < stocks.size(); i++) {

                        Stock s = stocks.get(i);

                        System.out.println(
                            s.name + " (" + s.symbol +
                            ") - Rs." + s.price);
                    }

                    break;


                case 2:

                    user1.buyStock(stocks, sc);

                    user1.saveData();

                    break;


                case 3:

                    user1.sellStock(sc);

                    user1.saveData();

                    break;


                case 4:

                    user1.portfolio.displayPortfolio();

                    break;


                case 5:

                    user1.displayHistory();

                    break;


                case 6:

                    user1.displayPerformance();

                    break;


                case 7:

                    user1.saveData();

                    running = false;

                    System.out.println(
                        "Thank You for Using Our Platform!");

                    break;


                default:

                    System.out.println("Invalid Choice! Try Again.");
            }
        }

        sc.close();
    }
}
