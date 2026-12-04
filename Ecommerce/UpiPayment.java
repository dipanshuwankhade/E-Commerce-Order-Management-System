package Ecommerce;

public class UpiPayment extends OnlinePayment
        implements Payment, Refundable, Reversible {

    public UpiPayment(String transactionId, double amount) {

        super(transactionId, amount);

        System.out.println("UpiPayment constructor called");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment completed using UPI");
        System.out.println("Paid Amount: " + amount);
    }

    @Override
    public void displayTransactionDetails() {
        System.out.println("UPI Transaction ID: " + getTransactionId());
        System.out.println("Transaction Amount: " + getAmount());
    }

    @Override
    public void process() {

        Refundable.super.process();

        Reversible.super.process();
    }
}