package Ecommerce;

public interface Reversible
{
    default void process(){

        System.out.println("Reversible process");
    }
}
