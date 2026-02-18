import java.util.ArrayList;
import java.util.Scanner;

class Product {
    int id;
    String name;
    String category;
    String size;
    double price;
    int stock;

    Product(int id, String name, String category, String size, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.size = size;
        this.price = price;
        this.stock = stock;
    }
}

public class ClothingManagementSystem {

    static ArrayList<Product> products = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("===== CLOTHING MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Stock");
            System.out.println("4. Sell Product");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    updateStock();
                    break;
                case 4:
                    sellProduct();
                    break;
                case 5:
                    System.out.println("Thank you! 👋");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice!\n");
            }
        }
    }

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category (Shirt/Pant/etc): ");
        String category = sc.nextLine();

        System.out.print("Enter Size (S/M/L/XL): ");
        String size = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        products.add(new Product(id, name, category, size, price, stock));
        System.out.println("✅ Product added successfully!\n");
    }

    static void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("❌ No products available.\n");
            return;
        }

        System.out.println("\nAvailable Products:");
        for (Product p : products) {
            System.out.println("ID: " + p.id +
                    " | Name: " + p.name +
                    " | Category: " + p.category +
                    " | Size: " + p.size +
                    " | Price: " + p.price +
                    " | Stock: " + p.stock);
        }
        System.out.println();
    }

    static void updateStock() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        for (Product p : products) {
            if (p.id == id) {
                System.out.print("Enter New Stock Quantity: ");
                p.stock = sc.nextInt();
                System.out.println("✅ Stock updated successfully!\n");
                return;
            }
        }

        System.out.println("❌ Product not found!\n");
    }

    static void sellProduct() {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        for (Product p : products) {
            if (p.id == id) {
                System.out.print("Enter Quantity to Sell: ");
                int quantity = sc.nextInt();

                if (quantity > p.stock) {
                    System.out.println("❌ Not enough stock!\n");
                } else {
                    p.stock -= quantity;
                    double total = quantity * p.price;
                    System.out.println("✅ Sale successful! Total: " + total + "\n");
                }
                return;
            }
        }

        System.out.println("❌ Product not found!\n");
    }
}
