package model;

public class PortfolioHoldings {
    private final int portfolioId;
    private final int stockId;
    private final int quantity_owned;
    private final double averagePrice;
    private final String stockSymbol;

    public int getPortfolioId(){return portfolioId;}
    public int getStockId(){return stockId;}
    public int getQuantity_owned(){return quantity_owned;}
    public double getAveragePrice(){return averagePrice;}
    public String getStockSymbol() {return stockSymbol;}

    public static class Builder{
        private int portfolioId;
        private int stockId;
        private int quantity_owned;
        private double averagePrice;
        private String stockSymbol;

        public Builder(){}

        public Builder setPortfolioId(int portfolioId) {this.portfolioId = portfolioId; return this;}
        public Builder setStockId(int stockId){this.stockId = stockId; return this;}
        public Builder setQuantity_owned(int quantity_owned){this.quantity_owned = quantity_owned; return this;}
        public Builder setAveragePrice(double averagePrice){this.averagePrice = averagePrice; return this;}
        public Builder setStockSymbol(String stockSymbol){this.stockSymbol = stockSymbol; return this;}

        public PortfolioHoldings build(){
            return  new PortfolioHoldings(this);
        }

    }

    private PortfolioHoldings(Builder builder){
        this.portfolioId = builder.portfolioId;
        this.stockId = builder.stockId;
        this.quantity_owned = builder.quantity_owned;
        this.averagePrice = builder.averagePrice;
        this.stockSymbol = builder.stockSymbol;
    }

    @Override
    public String toString(){
        return "Portfolio{" +
                ", portfolioId=" + portfolioId +
                ", stockSymbol=" + stockSymbol +
                ", stockId=" + stockId +
                ", quantity_owned="+ quantity_owned +
                ", averagePrice=" + averagePrice + "}";
    }
}








