package Ecommerce;

public class CardPayment extends OnlinePayment implements Payment {

    public CardPayment(String transactionId, double amount) {

        super(transactionId, amount);

        System.out.println("CardPayment constructor called");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Payment completed using Card");
        System.out.println("Paid Amount: " + amount);
    }

    @Override
    public void displayTransactionDetails() {
        System.out.println("Card Transaction ID: " + getTransactionId());
        System.out.println("Transaction Amount: " + getAmount());
    }
}