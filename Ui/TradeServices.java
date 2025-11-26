package Ui;

import service.TradeResult;

import java.sql.SQLException;

import static Ui.UserInterface.askWannaGoBackToMainMenuOrNot;
import static service.Buy.tradeBuy;
import static service.Sell.tradeSell;
import static util.ConsoleScanner.scanner;


public class TradeServices {

    public static void trade(int userId) throws SQLException {

        while (true) {

            System.out.println("1. BUY shares");
            System.out.println("2. SELL shares");
            System.out.println("3. Back to main menu.");
            System.out.println();
            System.out.print("Please enter a number of your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number: ");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            if (choice < 1 || choice > 3) {
                System.out.println("Please enter a number between 1 and 3");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("Available shares to buy: ");
                    System.out.println();
                    StocksUI.showAllStocks();
                    System.out.println();
                    buy(userId);
                    break;

                case 2:
                    PortfolioUi.viewPortfolio(userId);
                    sell(userId);
                    break;

                case 3:
                    askWannaGoBackToMainMenuOrNot(userId);
                    return;
            }
        }
    }


    public static void buy(int userId) throws SQLException {

        int userStock;
        int userQt;

        // Ask for stock ID
        while (true) {
            System.out.print("Enter a stock ID to buy: ");

            if (scanner.hasNextInt()) {
                userStock = scanner.nextInt();
                if (userStock > 0) break;
                System.out.println("Please enter a valid stock ID.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        // Ask for quantity
        while (true) {
            System.out.print("How much quantities you wanna buy: ");

            if (scanner.hasNextInt()) {
                userQt = scanner.nextInt();
                if (userQt > 0) break;
                System.out.println("Quantity must be greater than 0.");
            } else {
                System.out.println("Please enter a valid number for quantity.");
                scanner.next();
            }
        }

        // invoke tradeBuy()
        System.out.println();
        TradeResult result = tradeBuy(userId, userStock, userQt);
        System.out.println(result.getMessage());
        System.out.println();

        // Ask to trade again
        while (true) {

            System.out.print("Do you wanna trade again? (YES or NO): ");
            String tradeAgain = scanner.next().trim().toUpperCase();

            if (tradeAgain.equals("YES")) {
                System.out.println();
                return; // Go back to trade()
            } else if (tradeAgain.equals("NO")) {
                askWannaGoBackToMainMenuOrNot(userId);
                return;
            } else {
                System.out.println("Please enter YES or NO correctly.");
            }
        }
    }


    public static void sell(int userId) throws SQLException {

        int userStock;
        int userQt;

        // Ask for stock ID
        while (true) {
            System.out.print("Enter a stock ID to sell: ");

            if (scanner.hasNextInt()) {
                userStock = scanner.nextInt();
                if (userStock > 0) break;
                System.out.println("Please enter a valid stock ID.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }

        // Ask for quantity
        while (true) {
            System.out.print("How much quantities you wanna sell: ");

            if (scanner.hasNextInt()) {
                userQt = scanner.nextInt();
                if (userQt > 0) break;
                System.out.println("Quantity must be greater than 0.");
            } else {
                System.out.println("Please enter a valid number for share quantity.");
                scanner.next();
            }
        }

        // Process Sell
        System.out.println();
        TradeResult result = tradeSell(userId, userStock, userQt);
        System.out.println(result.getMessage());
        System.out.println();

        // Ask to trade again
        while (true) {

            System.out.print("Do you wanna trade again? (YES or NO): ");
            String tradeAgain = scanner.next().trim().toUpperCase();

            if (tradeAgain.equals("YES")) {
                System.out.println();
                return; // Go back to trade()
            } else if (tradeAgain.equals("NO")) {
                askWannaGoBackToMainMenuOrNot(userId);
                return;
            } else {
                System.out.println("Please enter YES or NO correctly.");
            }
        }
    }
}

