package model;


public class Portfolio {
    private final int userId;
    private final int portfolioId;


    public static class PortfolioBuilder{
        private int userId;
        private int portfolioId;

        public PortfolioBuilder(){}

        public PortfolioBuilder setUserId(int userId){
            this.userId = userId;
            return this;
        }

        public PortfolioBuilder setPortfolioId(int portfolioId){
            this.portfolioId = portfolioId;
            return this;
        }

        public Portfolio build(){
            return new Portfolio(this);
        }

    }

    private Portfolio(PortfolioBuilder builder){
        this.userId = builder.userId;
        this.portfolioId = builder.portfolioId;
    }

    public int getUserId(){return userId;}
    public int getPortfolioId(){return portfolioId;}


    @Override
    public String toString(){
        return "Portfolio{" +
                "userId=" + userId +
                ", portfolioId=" + portfolioId + "}";
    }

}
