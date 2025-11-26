package dao;

import model.Portfolio;

import java.sql.*;

import static util.ModeConfig.DEVELOPER_MODE;

public class PortfolioDAO {

    // this method returns portfolioId that will be used by insertHoldings()
    public static Portfolio returnPortfolioId(Connection con, int userId) throws SQLException{
        String checkQuery = "SELECT portfolio_id FROM portfolio WHERE user_id = ?";
        try(PreparedStatement ps = con.prepareStatement(checkQuery)){
            ps.setInt(1, userId);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return new Portfolio.PortfolioBuilder()
                            .setPortfolioId(rs.getInt("portfolio_id"))
                            .build();
                }
                else{
                    String query = "INSERT INTO portfolio (user_id) VALUES (?)";
                    try( PreparedStatement psst = con.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)){
                        psst.setInt(1, userId);
                        psst.executeUpdate();
                        try(ResultSet rset = psst.getGeneratedKeys()){
                            if(rset.next()){
                                return new Portfolio.PortfolioBuilder()
                                        .setPortfolioId(rset.getInt(1))
                                        .build();
                            }
                            else {
//                                throw new SQLException("porfolio ID doesn't exists.");
                                return null;
                            }
                        }
                    }
                }
            }
        } catch(SQLException e){
            if(DEVELOPER_MODE){
                System.err.println("Database error while fetching portfolio id." + e.getMessage());
                throw e;
            }
            throw new SQLException("Error fetching your portfolio. Please try again.");
        }
    }
}
