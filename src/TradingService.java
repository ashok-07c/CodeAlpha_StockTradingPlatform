import java.util.ArrayList;

public class TradingService {

    ArrayList<Portfolio> portfolioList = new ArrayList<>();
    Transaction t = new Transaction();

    public void buyStock(String stockName, int quantity, double buyPrice) {
        Portfolio p = new Portfolio();
        p.stockName = stockName;
        p.quantity = quantity;
        p.buyPrice = buyPrice;

        portfolioList.add(p);
        System.out.println("Stock Succesfully Purchased");
    }

    public void viewPortfolio() {
        if (portfolioList.size() == 0) {
            System.out.println("Portfolio is Empty");
            return;
        } else {
            System.out.println("====PortFolio====");
            double totalInvestment = 0;
            for (Portfolio p : portfolioList) {
                double investment = p.quantity * p.buyPrice;

                totalInvestment = totalInvestment + investment;

                System.out.println("Stock Name : " + p.stockName);

                System.out.println("Quantity   : " + p.quantity);

                System.out.println("Buy Price  : " + p.buyPrice);

                System.out.println("Investment : " + investment);

                System.out.println("---------------------------");
            }
            System.out.println("Total Investment :" + totalInvestment);
        }
    }

    public void sellStock(String stockName, int quantity) {

        boolean found = false;
        for (Portfolio p : portfolioList) {
            t.transactionType = "SELL";
            t.stockName = stockName;
            t.quantity = quantity;
            t.price = p.buyPrice;
            t.transactionList.add(t);
            if (p.stockName.equalsIgnoreCase(stockName)) {
                found = true;
                if (quantity > p.quantity) {
                    System.out.println("Not Enough Stocks");
                } else {
                    p.quantity -= quantity;
                    System.out.println("Stock Sold Succesfully");
                }
                return;
            }
        }
        if (found == false) {
            System.out.println("Stock Not found");
        }
    }

    public void calculateProfitLoss(Market market) {
        if (portfolioList.size() == 0) {
            System.out.println("Portfolio is Empty");
            return;
        }
        System.out.println("\n===== PROFIT / LOSS REPORT =====");
        double totalProfitLoss = 0;
        for (Portfolio p : portfolioList) {
            double currentPrice = 0;
            for (Stock s : market.marketStocks) {
                if (s.stockName.equalsIgnoreCase(p.stockName)) {
                    currentPrice = s.stockPrice;
                }
            }
            double profitLoss = (currentPrice - p.buyPrice) * p.quantity;
            totalProfitLoss = totalProfitLoss + profitLoss;
            System.out.println("Stock Name   : " + p.stockName);
            System.out.println("Buy Price    : " + p.buyPrice);
            System.out.println("Current Price: " + currentPrice);
            System.out.println("Quantity     : " + p.quantity);
            System.out.println("Profit/Loss  : " + profitLoss);
            System.out.println("-------------------------------");
        }

        System.out.println("Total Profit/Loss : " + totalProfitLoss);
    }

    public void viewTransactions() {
        if (t.transactionList.size() == 0) {
            System.out.println("No Transactions Found");
            return;
        }
        System.out.println("\n===== TRANSACTION HISTORY =====");
        for (Transaction tn : t.transactionList) {
            System.out.println("Type      : " + tn.transactionType);
            System.out.println("Stock Name: " + tn.stockName);
            System.out.println("Quantity  : " + tn.quantity);
            System.out.println("Price     : " + tn.price);
            System.out.println("-----------------------------");
        }
    }

}