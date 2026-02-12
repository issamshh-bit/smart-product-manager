package service;

import model.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> products = new ArrayList<>();


    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Produit ajouté.");
    }

    public void displayProducts(){

        if(products.isEmpty()){
            System.out.println("Aucun produits disponible");
            return;
        }

        for (int i = 0; i < products.size(); i++){

            System.out.println(i + " -");
            products.get(i).displayInfo();

        }

    }

    public Product getProduct(int index){

        if(index >= 0 && index < products.size()){
            return products.get(index);
        }
        System.out.println("Index invalide");
        return null;
    }


}
