package model;

public class PhysicalProduct extends Product {

    public PhysicalProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public void pay() {
        System.out.println("Paiement en magasin pour : " + name);
    }

    @Override
    public void displayInfo() {
        System.out.println(name + " (Physique) - " + price + " €");
    }
}
