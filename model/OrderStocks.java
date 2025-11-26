package model;

public class OrderStocks {

    private final int stockOrderId;
    private final int orderId;
    private final int stockId;
    private final String orderType; // BUY or SELL
    private final int quantity;
    private final double priceAtOrder;
    private final double totalAmount;


    // getter methods

    public int getOrderId(){return orderId;}

    public int getStockOrderId() {
        return stockOrderId;
    }

    public double getPriceAtOrder() {
        return priceAtOrder;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public int getStockId() {
        return stockId;
    }

    public String getOrderType() {
        return orderType;
    }

    private OrderStocks(OrderStockBuilder builder){
        this.stockOrderId = builder.stockOrderId;
        this.orderId = builder.orderId;
        this.stockId = builder.stockId;
        this.orderType = builder.orderType;
        this.quantity = builder.quantity;
        this.priceAtOrder = builder.priceAtOrder;
        totalAmount = quantity * priceAtOrder;
    }

    public static class OrderStockBuilder{


        private int stockOrderId;
        private int orderId;
        private int stockId;
        private String orderType; // BUY or SELL
        private int quantity;
        private double priceAtOrder;
        private double totalAmount;


        public OrderStockBuilder(){}


        // setter
        public OrderStockBuilder setOrderId(int orderId) {
            this.orderId = orderId;
            return this;
        }

        public OrderStockBuilder setOrderType(String orderType) {
            this.orderType = orderType;
            return this;
        }

        public OrderStockBuilder setStockOrderId(int stockOrderId) {
            this.stockOrderId = stockOrderId;
            return this;
        }

        public OrderStockBuilder setStockId(int stockId) {
            this.stockId = stockId;
            return this;
        }

        public OrderStockBuilder setQuantity(int quantity) {
            this.quantity = quantity;
            setTotalAmount();
            return this;
        }

        public OrderStockBuilder setPriceAtOrder(double priceAtOrder) {
            this.priceAtOrder = priceAtOrder;
            setTotalAmount();
            return this;
        }

        public OrderStockBuilder setTotalAmount() {
            this.totalAmount = this.quantity * this.priceAtOrder;
            return this;
        }

        public OrderStocks orderStockBuild(){
            return new OrderStocks(this);
        }

    }

    @Override
    public String toString() {
        return "Order_Stocks{" +
                "stockOrderId="+ stockOrderId +
                ", orderId=" + orderId +
                ", stockId=" + stockId +
                ", orderType=" + orderType +
                ", quantity=" + quantity +
                ", priceAtOrder=" + priceAtOrder +
                ", totalAmount=" + totalAmount +"}";
    }

}






