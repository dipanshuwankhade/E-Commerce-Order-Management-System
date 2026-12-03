package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class Seller {

    private int sellerID;
    private String sellerName;
    private List<Product> products;

    public Seller(int sellerID, String sellerName, List<Product> products) {
        this.sellerID = sellerID;
        this.sellerName = sellerName;
        this.products = new ArrayList<>(products);
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayProducts() {

        System.out.println("Seller ID: " + sellerID);
        System.out.println("Seller Name: " + sellerName);
        System.out.println("Available Products:");

        for (Product product : products) {
            product.displayProduct();
            System.out.println();
        }
    }
}