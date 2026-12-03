package Ecommerce;

class Customer {
    private int customerId;
    private String name;
    private Address address;

   public  Customer(int customerId, String name, Address address){
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }
    public void displaytDetail(){
        System.out.println("Customer details");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + name);
        System.out.println("Customer Address: " + address);
    }
}