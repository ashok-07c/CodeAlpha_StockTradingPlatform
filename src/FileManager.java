import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    public void savePortfolio(TradingService ts) {
        try {
            FileWriter fw = new FileWriter("portfolio.txt");
            for (Portfolio p : ts.portfolioList) {
                fw.write(p.stockName + "," + p.quantity + "," + p.buyPrice + "\n");
            }
            fw.close();
            System.out.println("Portfolio Saved Successfully");
        }
        catch (IOException e) {
            System.out.println("Error Saving File");
        }
    }
}
