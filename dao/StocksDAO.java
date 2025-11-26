package dao;


import model.Stocks;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static util.ModeConfig.DEVELOPER_MODE;

public class StocksDAO {


    public static List<Stocks> showAllStocks()throws SQLException{
        String query = "SELECT * FROM stocks";

        List<Stocks> stockList = new ArrayList<>();

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)){
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Stocks stockObj = new Stocks.Builder()
                            .setStockId(rs.getInt("stock_id"))
                            .setStockSymbol(rs.getString("symbol"))
                            .setCompanyName(rs.getString("company_name"))
                            .setCMP(rs.getDouble("price"))
                            .build();

                    stockList.add(stockObj);
                }
            }
        }
        catch (SQLException e){
            if (DEVELOPER_MODE) {
                System.err.println("Database error while fetching all stocks: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error showing all stocks. Please wait");
        }
        return stockList;
    }

    public static Stocks getStockById(int stockId) throws SQLException{

        String query = "SELECT * FROM  stocks WHERE stock_id = ?";

        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, stockId);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    return new Stocks.Builder()
                            .setStockId(rs.getInt("stock_id"))
                            .setStockSymbol(rs.getString("symbol"))
                            .setCompanyName(rs.getString("company_name"))
                            .setCMP(rs.getDouble("price"))
                            .build();
                }
            }
            return null;
        }
        catch (SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error getting stock ID: "+ e.getMessage());
                throw e;
            }
            throw new SQLException("Error getting stock ID. Please wait");
        }
    }

    public static Stocks getSymbolById(int stockId) throws SQLException{

        String query = "SELECT symbol FROM stocks WHERE stock_id = ?";


        try(Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query)){
            ps.setInt(1, stockId);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new Stocks.Builder()
                            .setStockId(stockId)
                            .setStockSymbol(rs.getString("symbol"))
                            .build();
                }
                else{
                    return null;
                }
            }
        } catch(SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("No Stock symbol found for the given stock id");
                throw e;
            }
            throw new SQLException("Stock Symbol not found for the given ID");
        }

    }


}
