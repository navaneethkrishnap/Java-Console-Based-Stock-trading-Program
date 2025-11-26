package dao;


import model.TransactionLog;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static util.ModeConfig.DEVELOPER_MODE;

public class TransactionLogDAO {

    public static void logTransaction(Connection con, int userId, int stockId, int orderId, String transactionType,
                                      int quantity, double priceAtTransaction) throws SQLException {
        String query = "INSERT INTO transaction_log " +
                "(user_id, stock_id, order_id, transaction_type, quantity, price_at_transaction) VALUES (?,?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, userId);
            ps.setInt(2, stockId);
            ps.setInt(3, orderId);
            ps.setString(4, transactionType);
            ps.setInt(5, quantity);
            ps.setDouble(6, priceAtTransaction);
            ps.executeUpdate();
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while logging transaction: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error while updating transaction. Please wait.");
        }
    }


    public static List<TransactionLog> showAllTransactions(int userId) throws SQLException {

        String showTransactions = "SELECT transaction_time,order_id, stock_id, transaction_type,quantity, price_at_transaction, total_amount FROM " +
                "transaction_log WHERE user_id = ?";

        List<TransactionLog> list = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(showTransactions)){
            ps.setInt(1, userId);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    TransactionLog obj = new TransactionLog.TransactionBuilder()
                            .setTransactionTime(rs.getTimestamp("transaction_time"))
                            .setTransactionType(rs.getString("transaction_type"))
                            .setOrderId(rs.getInt("order_id"))
                            .setStockId(rs.getInt("stock_id"))
                            .setQuantity(rs.getInt("quantity"))
                            .setPriceAtTransaction(rs.getDouble("price_at_transaction"))
                            .setTotalAmount(rs.getDouble("total_amount"))
                            .build();
                    list.add(obj);
                }
            }

        } catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while fetching all transactions: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error showing all transactions. please wait.");
        }
        return list;
    }



    public static List<TransactionLog> showBuyOnly(int userId) throws SQLException{
        String showTransactions = "SELECT transaction_time,order_id, stock_id, transaction_type,quantity, price_at_transaction, total_amount FROM " +
                "transaction_log WHERE user_id = ? AND transaction_type = ? ";

        List<TransactionLog> buyList = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(showTransactions)){
            ps.setInt(1, userId);
            ps.setString(2, "BUY");
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    TransactionLog buyObj = new TransactionLog.TransactionBuilder()
                            .setTransactionTime(rs.getTimestamp("transaction_time"))
                            .setStockId(rs.getInt("stock_id"))
                            .setOrderId(rs.getInt("order_id"))
                            .setTransactionType(rs.getString("transaction_type"))
                            .setQuantity(rs.getInt("quantity"))
                            .setPriceAtTransaction(rs.getDouble("price_at_transaction"))
                            .setTotalAmount(rs.getDouble("total_amount"))
                            .build();

                    buyList.add(buyObj);
                }
            }
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while fetching all buy transactions: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error showing buy only transactions. please wait.");
        }
        return buyList;
    }



    public static List<TransactionLog> showSellOnly(int userId) throws SQLException{
        String showTransactions = "SELECT transaction_time,order_id,stock_id, transaction_type,quantity, price_at_transaction, total_amount FROM " +
                "transaction_log WHERE user_id = ? AND transaction_type = ? ";

        List<TransactionLog> sellList = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(showTransactions)){

            ps.setInt(1, userId);
            ps.setString(2, "SELL");

            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){

                    TransactionLog sellObj = new TransactionLog.TransactionBuilder()
                            .setTransactionTime(rs.getTimestamp("transaction_time"))
                            .setOrderId(rs.getInt("order_id"))
                            .setStockId(rs.getInt("stock_id"))
                            .setTransactionType(rs.getString("transaction_type"))
                            .setQuantity(rs.getInt("quantity"))
                            .setPriceAtTransaction(rs.getDouble("price_at_transaction"))
                            .setTotalAmount(rs.getDouble("total_amount"))
                            .build();

                    sellList.add(sellObj);

                }
            }
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while fetching all sell transactions: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error while showing only sell transactions. please wait.");
        }
        return sellList;
    }
}
