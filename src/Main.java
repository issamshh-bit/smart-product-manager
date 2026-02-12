import model.DigitalProduct;
import model.PhysicalProduct;
import model.Product;
import service.ProductService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ProductService service = new ProductService();

        while (true) {
            System.out.println("\n=== Smart Product Manager ===");
            System.out.println("1. Ajouter un produit physique");
            System.out.println("2. Ajouter un produit digital");
            System.out.println("3. Afficher les produits");
            System.out.println("4. Payer un produit");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // vider buffer

            switch (choice) {
                case 1:
                    System.out.print("Nom : ");
                    String nameP = scanner.nextLine();
                    System.out.print("Prix : ");
                    double priceP = scanner.nextDouble();
                    service.addProduct(new PhysicalProduct(nameP, priceP));
                    break;

                case 2:
                    System.out.print("Nom : ");
                    String nameD = scanner.nextLine();
                    System.out.print("Prix : ");
                    double priceD = scanner.nextDouble();
                    service.addProduct(new DigitalProduct(nameD, priceD));
                    break;

                case 3:
                    service.displayProducts();
                    break;

                case 4:
                    service.displayProducts();
                    System.out.print("Index du produit à payer : ");
                    int index = scanner.nextInt();
                    Product p = service.getProduct(index);
                    if (p != null) {
                        p.pay();
                    }
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    scanner.close();
                    return;

                default:
                    System.out.println("Choix invalide.");
            }
        }
    }
}
