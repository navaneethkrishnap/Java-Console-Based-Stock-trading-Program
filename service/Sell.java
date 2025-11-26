package service;

import dao.*;
import model.Portfolio;
import model.Stocks;
import util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;
import static dao.OrdersDAO.insertOrder;
import static dao.OrdersDAO.updateOrderStatus;
import static util.ModeConfig.DEVELOPER_MODE;


public class Sell {

    public static TradeResult tradeSell(int userId, int stockId, int quantity) throws SQLException {
        String tradeType = "SELL";
        Stocks stock = StocksDAO.getStockById(stockId);
        if (stock == null) {
            return new TradeResult(false, "No such stock ID exists");
        }
        double priceAtOrder = stock.getCMP();
        double totalAmount = priceAtOrder * quantity;
        String status = "PENDING";


        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            int orderId = insertOrder(con, userId, status, totalAmount);

            Portfolio portfolioId = PortfolioDAO.returnPortfolioId(con, userId);

            int Pid;
            if (portfolioId == null) {
                return new TradeResult(false, "Unable to find your portfolio.Sell trade cancelled.");
            } else {
                Pid = portfolioId.getPortfolioId();
            }

            int holdingsUpdate = PortfolioHoldingsDAO.updateSellHoldings(con, Pid, orderId, stockId, quantity);

            if(holdingsUpdate != 1){
                updateOrderStatus(con,orderId,"CANCELLED");
                con.commit();
                return new TradeResult(false, "Trade cancelled.");
            }

            UsersDAO.addBalance(con, userId, totalAmount);
            OrderStocksDAO.insertOrderStocks(con, orderId, stockId, tradeType, quantity, priceAtOrder, totalAmount);
            TransactionLogDAO.logTransaction(con, userId, stockId, orderId, tradeType, quantity, priceAtOrder);

            updateOrderStatus(con,orderId,"EXECUTED");

            con.commit();
            return new TradeResult(true, "Sell trade executed successfully.");

        } catch (SQLException e) {
            if(DEVELOPER_MODE){
                System.err.println("Failed to place order." + e.getMessage());
            }
            if (con != null){
                try{
                    con.rollback();
                    if(DEVELOPER_MODE){
                        System.out.println("Transaction rolled back successfully.");
                    }
                } catch (SQLException rollbackex){
                    if(DEVELOPER_MODE){
                        System.err.println("Rollback failed: "+ rollbackex.getMessage());
                    }
                }
            }
            throw e;
        } finally {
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

