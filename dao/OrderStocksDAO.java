package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static util.ModeConfig.DEVELOPER_MODE;

public class OrderStocksDAO {


    public static void insertOrderStocks(Connection con, int orderId, int stockId, String trade_type, int quantity, double priceAtOrder, double totalAmount) throws SQLException {
        String orderStocksSQL = "INSERT INTO order_stocks(order_id, stock_id, order_type, quantity, price_at_order,total_amount) VALUES (?,?,?,?,?,?)";
        try(PreparedStatement psOrderStocks = con.prepareStatement(orderStocksSQL)){
            psOrderStocks.setInt(1,orderId);
            psOrderStocks.setInt(2,stockId);
            psOrderStocks.setString(3,trade_type);
            psOrderStocks.setInt(4, quantity);
            psOrderStocks.setDouble(5, priceAtOrder);
            psOrderStocks.setDouble(6,totalAmount);
            psOrderStocks.executeUpdate();
        } catch (SQLException e) {
            if (DEVELOPER_MODE) {
                System.err.println("Database error while updating order_stocks table: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Failed to update trade details. Please try again");
        }
    }

}
