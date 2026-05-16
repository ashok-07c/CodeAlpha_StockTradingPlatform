import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Market m = new Market();
        TradingService ts = new TradingService();
        FileManager fm = new FileManager();
        int choice;
        while (true) {
            System.out.println("===== Stock Trading Platform =====");
            System.out.println("1. View Market Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. View Portfolio");
            System.out.println("4. Sell Stock");
            System.out.println("5. View Profit/Loss");
            System.out.println("6. View Transactions");
            System.out.println("7. Save Portfolio");
            System.out.println("8. Exit");
            choice = sc.nextInt();
            if (choice == 1) {
                m.displayMarket();
            } else if (choice == 2) {
                String stockName;
                int quantity;
                double buyPrice = 0;
                sc.nextLine();
                System.out.println("Enter Stock name");
                stockName = sc.nextLine();
                System.out.println("Enter quantity to buy");
                quantity = sc.nextInt();
                for (Stock s : m.marketStocks) {

                    if (s.stockName.equalsIgnoreCase(stockName)) {

                        buyPrice = s.stockPrice;
                    }
                }
                if (buyPrice == 0) {
                    System.out.println("Stock not found");
                } else {
                    ts.buyStock(stockName, quantity, buyPrice);
                }
            } else if (choice == 3) {
                ts.viewPortfolio();
            } else if (choice == 4) {
                sc.nextLine();
                System.out.print("Enter Stock Name: ");
                String stockName = sc.nextLine();
                System.out.print("Enter Quantity to Sell: ");
                int quantity = sc.nextInt();
                ts.sellStock(stockName, quantity);
            } else if (choice == 5) {
                ts.calculateProfitLoss(m);
            } else if (choice == 6) {
                ts.viewTransactions();
            }else if(choice == 7){
                fm.savePortfolio(ts);
            } else if (choice == 8) {
                System.out.println("Program Ended Succesfully");
                break;
            }
        }
        sc.close();

    }
}