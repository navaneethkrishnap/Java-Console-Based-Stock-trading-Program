package service;



// as service layer only focuses on business logic
// I have included this class in service layer for simplicity

// this class instances are returned as results that are implemented  by Buy/Sell class methods.

public class TradeResult {
    private boolean success;
    private String message;

    public TradeResult(boolean success, String message){
        this.success = success;
        this.message = message;
    }

    public  boolean isSuccess(){
        return success;
    }

    public String getMessage(){
        return message;
    }
}
