package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderId;
    private List<OrderItem> items;

    Order() {
        super();
    }
    public Order(int orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity) {

        OrderItem item = new OrderItem(product, quantity);

        items.add(item);
    }

    public double calculateTotal() {

        double total = 0;

        for (OrderItem item : items) {
            total += item.calculateSubtotal();
        }

        return total;
    }

    public void displayOrder() {

        System.out.println("Order ID: " + orderId);
        System.out.println("Order Items:");

        for (OrderItem item : items) {
            item.displayOrderItem();
            System.out.println();
        }

        System.out.println("Total Amount: " + calculateTotal());
    }
}