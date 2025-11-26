package Ui;

import model.OrderDetails;
import model.OrderStocks;
import model.Orders;
import model.TransactionLog;

import java.sql.SQLException;
import java.util.List;

import static Ui.StocksUI.getTICKER;
import static Ui.UserInterface.askWannaGoBackToMainMenuOrNot;
import static dao.OrdersDAO.showAllOrdersObject;
import static dao.TransactionLogDAO.*;
import static util.ConsoleScanner.scanner;

public class Transactions {

    public static void viewTransactions(int userId) throws SQLException {


        while(true){

            System.out.println();
            System.out.println("----------------------------------------------------------------");
            System.out.println("Please note: for transactions only executed ones are shown.");
            System.out.println("----------------------------------------------------------------");
            System.out.println();
            System.out.println("1. Show only buy transactions");
            System.out.println("2. Show only sell transactions");
            System.out.println("3. Show all transactions");
            System.out.println("4. show all orders");
            System.out.println("5. Main menu or Exit");
            System.out.println();
            System.out.print("Select a number of your choice: ");

            while(!scanner.hasNextInt()){
                System.out.println("Invalid input. Please enter a number: ");
                scanner.next();
            }
            int choice = scanner.nextInt();

            if(choice < 1 || choice > 5){
                System.out.println("Please enter a number between 1 - 5");
                continue;
            }

            switch(choice){

                case 1:

                    List<TransactionLog> buyList = showBuyOnly(userId);

                    int buyCount = 1;
                    for(TransactionLog b : buyList){

                        System.out.println("----------Transaction #" + buyCount + "--------------------");
                        System.out.println("Time: "+ b.getTransactionTime());
                        System.out.println("Order ID: "+ b.getOrderId());
                        System.out.println("Stock ID: "+ b.getStockId());
                        System.out.println("Ticker: "+ getTICKER(b.getStockId()));
                        System.out.println("Transaction type: "+ b.getTransactionType());
                        System.out.println("Quantity: "+ b.getQuantity());
                        System.out.println("Each quantity price: "+ b.getPriceAtTransaction());
                        System.out.println("Total amount: " + String.format("%.2f", b.getTotalAmount()));
                        System.out.println("---------------------------------------------");

                        buyCount++;
                    }
                    break;

                case 2:

                    List<TransactionLog> sellList = showSellOnly(userId);
                    int sellCount = 1;

                    for(TransactionLog s : sellList){

                        System.out.println("----------Transaction #" + sellCount + "--------------------");
                        System.out.println("Time: "+ s.getTransactionTime());
                        System.out.println("Order ID: "+ s.getOrderId());
                        System.out.println("Stock ID: "+ s.getStockId());
                        System.out.println("Ticker: "+ getTICKER(s.getStockId()));
                        System.out.println("Transaction type: "+ s.getTransactionType());
                        System.out.println("Quantity: "+ s.getQuantity());
                        System.out.println("Each quantity price: "+ s.getPriceAtTransaction());
                        System.out.println("Total amount: " + String.format("%.2f", s.getTotalAmount()));
                        System.out.println("---------------------------------------------");

                        sellCount++;
                    }
                    break;

                case 3:

                    List<TransactionLog> allTransactions = showAllTransactions(userId);
                    int count = 1;

                    for(TransactionLog t : allTransactions){
                        System.out.println("----------Transaction #" + count + "--------------------");
                        System.out.println("Time: "+ t.getTransactionTime());
                        System.out.println("Order ID: "+ t.getOrderId());
                        System.out.println("Stock ID: "+ t.getStockId());
                        System.out.println("Ticker: "+ getTICKER(t.getStockId()));
                        System.out.println("Transaction type: "+ t.getTransactionType());
                        System.out.println("Quantity: "+ t.getQuantity());
                        System.out.println("Each quantity price: "+ t.getPriceAtTransaction());
                        System.out.println(String.format("Total amount: " + String.format("%.2f",t.getTotalAmount())));
                        System.out.println("---------------------------------------------");

                        count++;
                    }

                    break;

                case 4:
                    List<OrderDetails> ordersList = showAllOrdersObject(userId);

                    int orderCount = 1;

                    for(OrderDetails each : ordersList){

                        Orders o = each.getOrders();
                        OrderStocks os = each.getOrderStocks();

                        System.out.println("--------------Order #" +orderCount+"------------------");
                        System.out.println("Order ID: "+ o.getOrderId());
                        System.out.println("Stock ID: "+ os.getStockId());
                        System.out.println("Ticker: "+ getTICKER(os.getStockId()));
                        System.out.println("Order Time: "+ o.getOrderPlacementTime());
                        System.out.println("Order type: "+ os.getOrderType());
                        System.out.println("Quantity: "+ os.getQuantity());
                        System.out.println("Ordered Price: "+ os.getPriceAtOrder());
                        System.out.println("Total Amount: "+ o.getTotalAmount());
                        System.out.println("Order Status: " + o.getOrderStatus());
                        System.out.println("-----------------------------------------");

                        orderCount ++;

                    }

                    break;

                case 5: askWannaGoBackToMainMenuOrNot(userId);
                    return;
            }

            if(!showAgainTransaction(userId)){
                return;
            }
        }
    }

    // ask again to view transactions
    private static boolean showAgainTransaction(int userId) throws SQLException {
        while(true){
            System.out.println();
            System.out.println("1. To view other transactions");
            System.out.println("2. Main menu");
            System.out.println("Please enter your choice: ");

            while(!scanner.hasNextInt()){
                System.out.println("Invalid input. Enter number");
                scanner.next();
            }

            int choiceAgain = scanner.nextInt();
            if(choiceAgain == 1) return true;
            if(choiceAgain == 2){
                askWannaGoBackToMainMenuOrNot(userId);
                return false;
            }
            // if number out of range
            System.out.println("Please enter 1 or 2");
        }
    }


}
