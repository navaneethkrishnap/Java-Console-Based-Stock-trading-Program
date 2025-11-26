package service;

import dao.*;

import model.Portfolio;
import model.Stocks;
import util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

import static dao.OrdersDAO.updateOrderStatus;
import static util.ModeConfig.DEVELOPER_MODE;

public class Buy {


    public static TradeResult tradeBuy(int userId, int stockId, int quantity) throws SQLException {

        String tradeType = "BUY";

        Stocks stock = StocksDAO.getStockById(stockId);
        if(stock == null){
            return new TradeResult(false, "No such stock id exists.");
        }
        double priceAtOrder = stock.getCMP();
        double totalAmount = priceAtOrder * quantity;
        String status = "PENDING";


        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int orderId = OrdersDAO.insertOrder(con, userId, status, totalAmount);

            int balanceResult = UsersDAO.deductBalance(con, userId, orderId, totalAmount);

            if (balanceResult == -1) {
                updateOrderStatus(con, orderId, "CANCELLED");
                con.commit();
                return new TradeResult(false, "Trade cancelled due to insufficient funds.");
            }

            OrderStocksDAO.insertOrderStocks(con, orderId, stockId, tradeType, quantity, priceAtOrder, totalAmount);

            TransactionLogDAO.logTransaction(con, userId, stockId, orderId, tradeType, quantity, priceAtOrder);

            // update portfolio but before that check whether portfolio exists for given userId
            Portfolio portfolioId = PortfolioDAO.returnPortfolioId(con, userId);
            int Pid;
            if (portfolioId == null) {
                return new TradeResult(false, "Unable to find your portfolio.Buy trade cancelled.");
            } else {
                Pid = portfolioId.getPortfolioId();
            }
            PortfolioHoldingsDAO.updateBuyHoldings(con, Pid, orderId, stockId, quantity, priceAtOrder);
            updateOrderStatus(con, orderId, "EXECUTED");

            con.commit();
            return new TradeResult(true, "Buy trade executed successfully");

        } catch(SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Failed to place order." + e.getMessage());
            }

            if( con != null){
                try{
                    con.rollback();
                    if(DEVELOPER_MODE){
                        System.out.println("Transaction rolled back successfully.");
                    }

                } catch (SQLException rollBackEx){
                    if(DEVELOPER_MODE){
                        System.err.println("Rollback failed: " + rollBackEx.getMessage());
                    }
                }
            }
            throw e;
        } finally {
            // close the connection if an exception is thrown
            if(con != null){
                try{
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException closeEx){
                    if(DEVELOPER_MODE){
                        System.err.println("Failed to close connection: "+ closeEx.getMessage());
                    }
                }
            }
        }
    }
}
