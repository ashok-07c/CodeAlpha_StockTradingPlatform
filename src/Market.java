import java.util.ArrayList;

public class Market {

    ArrayList<Stock> marketStocks = new ArrayList<>();
    public Market(){
        Stock s1 = new Stock();
        Stock s2 = new Stock();
        Stock s3 = new Stock();

        s1.stockName = "TCS";
        s1.stockPrice = 30000;

        s2.stockName = "INFY";
        s2.stockPrice = 35000;

        s3.stockName = "RELIANCE";
        s3.stockPrice = 40000;

        marketStocks.add(s1);
        marketStocks.add(s2);
        marketStocks.add(s3);
        

    }
    public void displayMarket(){
        System.out.println("====Market Stocks====");
        for (Stock stock : marketStocks) {
            System.out.println("Stock Name : "+stock.stockName);
            System.out.println("Stock Price : "+stock.stockPrice);
            System.out.println("------------------------------");
        }
    }

}