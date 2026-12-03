package Ecommerce;

import java.util.ArrayList;
import java.util.List;

public class EcommerceOrderSystem {
    public static void main(String[] args) {
        Address address = new Address(1, "Sharad Pandit Road", "Pune", "411030");

        Customer customer = new Customer(101, "Dipanshu", address);

        customer.displaytDetail();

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

    }
}
