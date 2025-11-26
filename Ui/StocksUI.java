package Ui;

import dao.StocksDAO;
import model.Stocks;

import java.sql.SQLException;
import java.util.List;

import static dao.StocksDAO.getSymbolById;
import static util.ModeConfig.DEVELOPER_MODE;

public class StocksUI {
    public static String getTICKER(int stockId) throws SQLException {
        try{
            Stocks symbol = getSymbolById(stockId);

            if(symbol == null){
                System.out.println("stock symbol not found");
                return "nil";
            }else{
                return symbol.getStockSymbol();
            }
        } catch(SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("No Stock symbol found for the given stockid");
                throw e;
            }
            throw new SQLException("Stock Symbol not found for the given ID");
        }
    }

    public static void showAllStocks() throws SQLException {
        List<Stocks> stocks = StocksDAO.showAllStocks();
        for(Stocks each : stocks){
            System.out.println("(Stock ID: "+ each.getStockID()+")" +
                    ", (Ticker: "+ each.getStockSymbol()+")" +
                    ", (Company: "+ each.getCompanyName()+ ")" +
                    ", (CMP: "+ each.getCMP()+")");
        }
    }
}
