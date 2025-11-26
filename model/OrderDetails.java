package model;

/*
Note: this class is not a model of a table that exists in database but rather
implemented to hold the list of table orders and orderStocks for providing orders made by user
 */
// this is class designed to hold ArrayList of Orders and OrderStocks for showing orders made by user

public class OrderDetails {
    private Orders orders;
    private OrderStocks orderStocks;

    public OrderDetails(Orders orders, OrderStocks orderStocks){
        this.orders = orders;
        this.orderStocks = orderStocks;
    }

    public Orders getOrders(){
        return orders;
    }
    public OrderStocks getOrderStocks(){
        return orderStocks;
    }
}
