package Ui;

import dao.PortfolioHoldingsDAO;
import model.PortfolioHoldings;

import java.sql.SQLException;
import java.util.List;


public class PortfolioUi {

    public static void viewPortfolio(int userId) throws SQLException {

        List<PortfolioHoldings> portfolioList = PortfolioHoldingsDAO.showPortfolioHoldings(userId);

        if(portfolioList.isEmpty()){
            System.out.println("Your portfolio is empty. Kindly invest");
        } else{
            System.out.println();
            System.out.println("Available shares to sell: ");
            System.out.println("------------------------------------------");
            for(PortfolioHoldings p : portfolioList){
                System.out.println("Stock ID: " + p.getStockId()+
                        ", Ticker: " + p.getStockSymbol() +
                        ", Hold Quantity: "+ p.getQuantity_owned()+
                        ", Average price: "+ p.getAveragePrice());
            }
            System.out.println("------------------------------------------");
        }
    }
}
