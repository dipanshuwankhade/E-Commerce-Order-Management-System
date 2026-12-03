package Ecommerce;

public class Address {
    private int houseNo;
    private String city;
    private String street;
    private String pincode;

   public Address(int houseNo, String city, String street, String pincode) {
        this.houseNo = houseNo;
        this.city = city;
        this.street = street;
        this.pincode = pincode;
    }
    @Override
    public String toString(){
        return houseNo + " " + city + " " + street + " " + pincode;
    }

}

