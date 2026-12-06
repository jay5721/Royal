import java.util.Scanner;

class Product {
    int id;
    String name;
    double price;
    int quantity;
    String category;
}

public class ProductApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Product p = new Product();

        System.out.print("Enter Product ID: ");
        p.id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Product Name: ");
        p.name = sc.nextLine();

        System.out.print("Enter Product Price: ");
        p.price = sc.nextDouble();

        System.out.print("Enter Product Quantity: ");
        p.quantity = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Product Category: ");
        p.category = sc.nextLine();

        System.out.println("\n--- Product Details ---");
        System.out.println("ID: " + p.id);
        System.out.println("Name: " + p.name);
        System.out.println("Price: " + p.price);
        System.out.println("Quantity: " + p.quantity);
            System.out.println("Category: " + p.category);
        }
    }
}