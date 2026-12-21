import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class StockDCASimulator {
    public static void main(String args[]) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Stock Simulator!");
        System.out.println("Enter a ticker (E.g NVDA): ");
        String ticker = input.next().toUpperCase();

        System.out.println("Please enter your desired monthly investment amount!");
        double monthlyInvestment = input.nextDouble();

        while (monthlyInvestment <= 0.0 || monthlyInvestment > 1000000) {
            System.out.println("Invalid input. Please try again.");
            monthlyInvestment = input.nextDouble();
        }

        input.close();

        double cashSpent = 0.0;
        double totalShares = 0.0;

        ArrayList<Double> stockPrices = new ArrayList<>();
        ArrayList<String> stockDates = new ArrayList<>();

        try {
            File priceFile = new File(ticker + ".csv");
            Scanner fileScanner = new Scanner(priceFile);

            if(fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                
                if (parts.length < 6) {
                    continue;
                }

                try {
                    double price = Double.parseDouble(parts[5]);
                    stockPrices.add(price);
                    stockDates.add(parts[0]);
                } catch (NumberFormatException e) {
                    
                }
            }

            fileScanner.close();

        } catch (FileNotFoundException exception) {
                System.out.println("Error: File not found.");
                return;
        }

        if (stockPrices.isEmpty()) {
            System.out.println("Error: There was no price data found for " + ticker + ".");
            return;
        }
        for (int i = 0; i < stockPrices.size();i++) {
            double currentPrice = stockPrices.get(i);
            cashSpent += monthlyInvestment;
            double sharesBought = monthlyInvestment / currentPrice;
            totalShares += sharesBought;

            System.out.printf("Date: %s, Stock Price: %.2f, Shares Bought: %.2f%n", stockDates.get(i), currentPrice, sharesBought);
        }

        double finalStockPrice = stockPrices.get(stockPrices.size()- 1);
        double currentPortfolioValue = totalShares * finalStockPrice;

        double totalProfit = currentPortfolioValue - cashSpent;

        System.out.println();
        System.out.println("PORTFOLIO OVERVIEW");
        System.out.printf("Total Money Invested: $%.2f%n", cashSpent);
        System.out.printf("Total Number of Shares: %.2f shares%n", totalShares);
        System.out.printf("Current Value of Portfolio: $%.2f%n", currentPortfolioValue);
        System.out.printf("Total Profit: $%.2f%n", totalProfit);
    }
}
 