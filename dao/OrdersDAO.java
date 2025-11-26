package dao;

import model.OrderDetails;
import model.OrderStocks;
import model.Orders;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static util.ModeConfig.DEVELOPER_MODE;


public class OrdersDAO {

    public static void updateOrderStatus(Connection con, int orderId, String updateStatus)throws SQLException{
        String query = "UPDATE orders SET order_status = ? WHERE order_id = ?";
        try(PreparedStatement ps = con.prepareStatement(query)){
            ps.setString(1, updateStatus);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while updating order_status: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your order status. Please try again");
        }
    }

    public static int insertOrder(Connection con, int userId,String status, double totalAmount) throws SQLException{

        String ordersInsertSQL = "INSERT INTO orders (user_id, order_status, total_amount) VALUES (?,?,?)";

        try(PreparedStatement ps = con.prepareStatement(ordersInsertSQL, PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,userId);
            ps.setString(2,status);
            ps.setDouble(3,totalAmount);
            ps.executeUpdate();

            try(ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()){
                    return rs.getInt(1);
                } else{
                    throw new SQLException("Failed to get order ID.");
                }
            }
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while inserting order: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your order. Please try again.");
        }
    }



    public static List<OrderDetails> showAllOrdersObject(int userId) throws SQLException{
        String leftJoinQuery = "SELECT o.order_id, o.order_placement_time, o.order_status, o.total_amount, os.stock_id, os.order_type," +
                "os.quantity, os.price_at_order " +
                "FROM orders o LEFT JOIN order_stocks os ON o.order_id = os.order_id" +
                " WHERE o.user_id = ?" +
                " ORDER BY o.order_id";

        List<OrderDetails> res = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(leftJoinQuery)){
            ps.setInt(1, userId);

            try(ResultSet rs = ps.executeQuery()){

                while(rs.next()){

                    Orders orders = new Orders.OrderBuilder()
                            .setOrderStatus(rs.getString("order_status"))
                            .setOrderPlacementTime(rs.getTimestamp("order_placement_time"))
                            .setOrderId(rs.getInt("order_id"))
                            .setTotalAmount(rs.getDouble("total_amount"))
                            .orderBuild();

                    OrderStocks orderStocks = new OrderStocks.OrderStockBuilder()
                            .setOrderId(rs.getInt("order_id"))
                            .setOrderType(rs.getString("order_type"))
                            .setPriceAtOrder(rs.getDouble("price_at_order"))
                            .setQuantity(rs.getInt("quantity"))
                            .setStockId(rs.getInt("stock_id"))
                            .orderStockBuild();

                    res.add(new OrderDetails(orders,orderStocks));
                }
            }
        } catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Error showing all the orders." + e.getMessage());
                throw e;
            }
            throw new SQLException("Error showing all your orders. please try again.");
        }

        return res;
    }
}
