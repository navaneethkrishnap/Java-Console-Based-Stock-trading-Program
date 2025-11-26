package model;

import java.sql.Timestamp;

public class TransactionLog {

    private final int transactionId;
    private final int userId;
    private final int stockId;
    private final int orderId;
    private final String transactionType;
    private final int quantity;
    private final double priceAtTransaction;
    private final Timestamp transactionTime;
    private final double totalAmount ;


    // getter methods

    public int getTransactionId() {
        return transactionId;
    }

    public int getUserId() {
        return userId;
    }

    public int getStockId() {
        return stockId;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtTransaction() {
        return priceAtTransaction;
    }

    public Timestamp getTransactionTime() {
        return transactionTime;
    }

    public double getTotalAmount() {
        return totalAmount;
    }


    public static class TransactionBuilder{
        private int transactionId;
        private int userId;
        private int stockId;
        private int orderId;
        private String transactionType;
        private int quantity;
        private double priceAtTransaction;
        private Timestamp transactionTime;
        private double totalAmount ;


        public TransactionBuilder(){}


        public TransactionBuilder setStockId(int stockId) {
            this.stockId = stockId;
            return this;
        }

        public TransactionBuilder setOrderId(int orderId) {
            this.orderId = orderId;
            return this;
        }

        public TransactionBuilder setTransactionId(int transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public TransactionBuilder setTransactionTime(Timestamp transactionTime) {
            this.transactionTime = transactionTime;
            return this;
        }

        public TransactionBuilder setTransactionType(String transactionType) {
            this.transactionType = transactionType;
            return this;
        }

        public TransactionBuilder setQuantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public TransactionBuilder setPriceAtTransaction(double priceAtTransaction) {
            this.priceAtTransaction = priceAtTransaction;
            return this;
        }

        public TransactionBuilder setTotalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public TransactionBuilder setUserId(int userId) {
            this.userId = userId;
            return this;
        }

        public TransactionLog build(){
            return new TransactionLog(this);
        }
    }

    private TransactionLog(TransactionBuilder builder){
        this.transactionId = builder.transactionId;
        this.userId = builder.userId;
        this.stockId = builder.stockId;
        this.orderId = builder.orderId;
        this.transactionTime = builder.transactionTime;
        this.transactionType = builder.transactionType;
        this.quantity = builder.quantity;
        this.priceAtTransaction = builder.priceAtTransaction;
        this.totalAmount = builder.totalAmount;
    }


    @Override
    public String toString(){
        return "TransactionLog{" +
                "transactionId=" + transactionId +
                ", userId=" + userId +
                ", stockId=" + stockId +
                ", orderId=" + orderId +
                ", transactionType=" + transactionType +
                ", quantity=" + quantity +
                ", priceAtTransaction=" + priceAtTransaction +
                ", transactionTime=" + transactionTime +
                ", totalAmount=" + getTotalAmount() + "}";
    }
}

