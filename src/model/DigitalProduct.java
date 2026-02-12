package model;

public class DigitalProduct extends Product {

    public DigitalProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public void pay() {
        System.out.println("Paiement en ligne pour : " + name);
    }

    @Override
    public void displayInfo() {
        System.out.println(name + " (Digital) - " + price + " €");
    }
}
