package Ecommerce;

public class OrderItem {

    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double calculateSubtotal() {
        return product.getProductPrice() * quantity;
    }

    public void displayOrderItem() {
        System.out.println("Product Name: " + product.getProductName());
        System.out.println("Product Price: " + product.getProductPrice());
        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal: " + calculateSubtotal());
    }
}