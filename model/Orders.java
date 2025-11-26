package model;

import java.sql.Timestamp;

public class Orders {

    private final int orderId;
    private final int userId;
    private final Timestamp orderPlacementTime;
    private final String orderStatus;// PENDING, EXECUTED, DECLINED, CANCELLED
    private final double totalAmount;

    private Orders(OrderBuilder builder){
        this.orderId = builder.orderId;
        this.userId = builder.userId;
        this.orderStatus = builder.orderStatus;
        this.orderPlacementTime = builder.orderPlacementTime;
        this.totalAmount = builder.totalAmount;
    }

    public int getOrderId(){ return orderId;}
    public int getUserId(){return userId;}
    public Timestamp getOrderPlacementTime(){return orderPlacementTime;}
    //    public Timestamp getExecutionTime(){return executionTime;}
    public String getOrderStatus(){return orderStatus;}
    public double getTotalAmount(){return totalAmount;}

    public static class OrderBuilder{

        // fields
        private int orderId;
        private int userId;
        private Timestamp orderPlacementTime;
        private String orderStatus;// PENDING, EXECUTED, DECLINED, CANCELLED
        private double totalAmount;

        public OrderBuilder(){ }

        public OrderBuilder setOrderId(int orderId){
            this.orderId =  orderId;
            return this;
        }
        public OrderBuilder setUserId(int userId){
            this.userId = userId;
            return this;
        }
        public OrderBuilder setOrderPlacementTime(Timestamp orderPlacementTime){
            this.orderPlacementTime = orderPlacementTime;
            return this;
        }

        public OrderBuilder setOrderStatus(String orderStatus){
            this.orderStatus = orderStatus;
            return this;
        }

        public OrderBuilder setTotalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public Orders orderBuild(){
            return new Orders(this);
        }
    }

    @Override
    public String toString(){
        return "Order{" +
                "orderId=" + orderId +
                ", userId="+userId +
                ", orderPlacementTime=" + orderPlacementTime+
//                    ", executionTime=" + executionTime+
                ", status="+ orderStatus +
                ", totalAmount= "+ totalAmount + "}";
    }
}




