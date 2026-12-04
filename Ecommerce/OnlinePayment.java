package Ecommerce;

public abstract class OnlinePayment {

    private String transactionId;
    private double amount;

    public OnlinePayment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;

        System.out.println("OnlinePayment constructor called");
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return  amount;
    }

    public abstract void displayTransactionDetails();
}