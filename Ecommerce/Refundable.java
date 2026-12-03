package Ecommerce;

public interface Refundable {

    default void process() {
        System.out.println("Refund processing initiated");
    }
}