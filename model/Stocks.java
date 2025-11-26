package model;

public class Stocks {
    private final int stockId;
    private final String stockSymbol;
    private final String companyName;
    private final double CMP; // current market price



    public int getStockID() {
        return stockId;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getCMP() {
        return CMP;
    }


    public static class Builder {

        private int stockId;
        private String stockSymbol;
        private String companyName;
        private double CMP; // current market price


        public Builder() { }

        public Builder setStockId(int stockId) {
            this.stockId = stockId;
            return this;
        }

        public Builder setStockSymbol(String stockSymbol) {
            this.stockSymbol = stockSymbol;
            return this;
        }

        public Builder setCMP(double CMP) {
            this.CMP = CMP;
            return this;
        }

        public Builder setCompanyName(String companyName) {
            this.companyName = companyName;
            return this;
        }

        public Stocks build() {
            return new Stocks(this);
        }

    }

    private Stocks(Builder builder) {
        this.stockId = builder.stockId;
        this.stockSymbol = builder.stockSymbol;
        this.companyName = builder.companyName;
        this.CMP = builder.CMP;
    }

    @Override
    public String toString() {
        return "Stocks{" +
                "stockID=" + stockId +
                ", stockSymbol=" + stockSymbol +
                ", companyName=" + companyName +
                ", cmp=" + CMP + "}";
    }
}


