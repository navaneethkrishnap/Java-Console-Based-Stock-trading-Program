package dao;

import model.PortfolioHoldings;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static Ui.StocksUI.getTICKER;

import static util.ModeConfig.DEVELOPER_MODE;

public class PortfolioHoldingsDAO {

    public static List<PortfolioHoldings> showPortfolioHoldings(int userId) throws SQLException {

        String findPortfolioIdSQL = "SELECT portfolio_id FROM portfolio WHERE user_id = ?";
        String getPortfolioSQL = "SELECT stock_id, quantity_owned, average_price FROM portfolio_holdings WHERE portfolio_id = ?";


        List<PortfolioHoldings> holdingsList = new ArrayList<>();
        try(Connection con = DBConnection.getConnection();
            PreparedStatement findPID = con.prepareStatement(findPortfolioIdSQL)){

            findPID.setInt(1, userId);

            int portfolioId;

            try(ResultSet rs = findPID.executeQuery()){
                if(rs.next()){
                    portfolioId = rs.getInt("portfolio_id");
                } else{
                    return holdingsList;
                }
            }



            try(PreparedStatement getPortfolio = con.prepareStatement(getPortfolioSQL)){
                getPortfolio.setInt(1,portfolioId);

                try(ResultSet rs = getPortfolio.executeQuery()){

                    while(rs.next()){

                        PortfolioHoldings holdingsObj = new PortfolioHoldings.Builder()
                                .setAveragePrice(rs.getDouble("average_price"))
                                .setStockId(rs.getInt("stock_id"))
                                .setQuantity_owned(rs.getInt("quantity_owned"))
                                .setStockSymbol(getTICKER(rs.getInt("stock_id")))
                                .build();

                        holdingsList.add(holdingsObj);

                    }

                }
            }
        }
        catch(SQLException e){
            if(DEVELOPER_MODE){
                System.out.println("Database error while fetching portfolio holdings: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error fetching your portfolio. Please try again.");
        }
        return holdingsList;
    }


    public static int updateSellHoldings(Connection con, int portfolioId,int orderId, int stockId,
                                      int quantity) throws SQLException {


        String query = "SELECT quantity_owned, average_price FROM portfolio_holdings WHERE portfolio_id = ? AND stock_id = ?";

        try(PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, portfolioId);
            ps.setInt(2,stockId);

            try(ResultSet rs = ps.executeQuery()){
                    if(rs.next()){

                        // Check how many quantity do the user holdings
                        // average price stays same when user sells but for consistency of data am use it to update the table
                        int currentStockQuantity = rs.getInt("quantity_owned");
                        double updatedAvgPrice = rs.getDouble("average_price");

                        if(currentStockQuantity < quantity){
                            OrdersDAO.updateOrderStatus(con, orderId, "CANCELLED");
                            System.out.println("You can only sell maximum of "+ currentStockQuantity+ " shares.");
                            return -1;
                        }

                        int updatedQuantity = currentStockQuantity - quantity;

                        if(updatedQuantity == 0){
                            String deleteHoldings = "DELETE FROM portfolio_holdings WHERE portfolio_id = ? " +
                                    "AND stock_id = ?";

                            try(PreparedStatement deletePS = con.prepareStatement(deleteHoldings)){
                                deletePS.setInt(1, portfolioId);
                                deletePS.setInt(2, stockId);
                                deletePS.executeUpdate();
                                OrdersDAO.updateOrderStatus(con,orderId, "EXECUTED");
                                return 1;
                            }
                        } else{
                            String updateQuery = "UPDATE portfolio_holdings SET quantity_owned = ?," +
                                    "average_price = ? WHERE portfolio_id = ? AND stock_id = ?";
                            try(PreparedStatement psUpdate = con.prepareStatement(updateQuery)){
                                psUpdate.setInt(1, updatedQuantity);
                                psUpdate.setDouble(2, updatedAvgPrice);
                                psUpdate.setInt(3,portfolioId);
                                psUpdate.setInt(4, stockId);
                                psUpdate.executeUpdate();
                                return 1;
                            }
                        }
                    }
                    else {
                        System.out.println("You currently do not hold any shares of this stock to sell.");
                        return 0;
                    }
            }
        } catch(SQLException e){
           if(DEVELOPER_MODE){
               System.err.println("Database error while updating holdings." + e.getMessage());
               throw e;
           }
           throw  new SQLException("Error updating your portfolio holdings.");
        }
    }

    public static void updateBuyHoldings(Connection con, int portfolioId,int orderId, int stockId,
                                      int quantity, double CMP) throws SQLException {

        String query = "SELECT quantity_owned, average_price FROM portfolio_holdings WHERE portfolio_id = ? AND stock_id = ?";

        try(PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, portfolioId);
            ps.setInt(2,stockId);

            try(ResultSet rs = ps.executeQuery()){

                    // check whether user has old data to update the holdings and average price
                    if(rs.next()){
                        int oldQuantity = rs.getInt("quantity_owned");
                        double oldAvgPrice = rs.getDouble("average_price");

                        double newAvgPrice = ((oldAvgPrice * oldQuantity
                        ) + (CMP * quantity)) / (oldQuantity + quantity);
                        int newTotalQuantity = oldQuantity + quantity;

                        String updateQuery = "UPDATE portfolio_holdings SET quantity_owned = ?, average_price = ? WHERE stock_id " +
                                "= ? AND portfolio_id = ?";

                        try(PreparedStatement updatePS = con.prepareStatement(updateQuery)){
                            updatePS.setInt(1,newTotalQuantity);
                            updatePS.setDouble(2,newAvgPrice);
                            updatePS.setInt(3, stockId);
                            updatePS.setInt(4, portfolioId);
                            updatePS.executeUpdate();

                        }
                    }
                    else {
                        String insertHoldings = "INSERT INTO portfolio_holdings (portfolio_id, stock_id, quantity_owned, average_price" +
                                ") VALUES (?,?,?,?)";

                        try(PreparedStatement insertPS = con.prepareStatement(insertHoldings)){
                            insertPS.setInt(1, portfolioId);
                            insertPS.setInt(2, stockId);
                            insertPS.setInt(3, quantity);
                            insertPS.setDouble(4,CMP);
                            insertPS.executeUpdate();


                        }
                    }
            }
        } catch(SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while updating holdings." + e.getMessage());
                throw e;
            }
            throw new SQLException("Error updating your portfolio holdings.");
        }
    }


}