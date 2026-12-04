package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class EcommerceOrderSystem {
    public static void main(String[] args) {
        Address address = new Address(1, "Sharad Pandit Road", "Pune", "411030");

        Customer customer = new Customer(101, "Dipanshu", address);

        customer.displayDetail();

        Product p1 = new Product(121, "Laptop", 65000);
        Product p2 = new Product(122, "Mobile", 20000);
        Product p3 = new Product(123, "Bottle", 5000);

        List<Product> productList = new ArrayList<Product>();
        productList.add(p1);
        productList.add(p2);
        productList.add(p3);

        Seller seller = new Seller(1,"ABC Electronics",productList);
        seller.displayProducts();

        Order order = new Order(504);

        order.addProduct(p1,2);
        order.addProduct(p1,1);

        order.displayOrder();
        double totalAmount = order.calculateTotal();

        System.out.println("\nTotal Amount to Pay: " + totalAmount);

        System.out.println("\n========================================");

        // UPI PAYMENT

        System.out.println("UPI PAYMENT");

        UpiPayment upiPayment = new UpiPayment(
                "UPI101", totalAmount
        );

        // Runtime polymorphism
//        Payment payment1 = upiPayment;

//        payment1.pay(totalAmount);

        upiPayment.displayTransactionDetails();

        // Default method conflict resolution
        upiPayment.process();

        System.out.println("\n========================================");

        // ==========================================
        // 5. CARD PAYMENT
        // ==========================================

        System.out.println("CARD PAYMENT");

        CardPayment cardPayment = new CardPayment(
                "CARD101", totalAmount
        );

        // Runtime polymorphism
        Payment payment2 = cardPayment;

        payment2.pay(totalAmount);

        cardPayment.displayTransactionDetails();


        System.out.println("E-Commerce Order System Execution Completed");
    }
}
