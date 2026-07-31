package PolymorphismAndAbstraction;

import java.util.Scanner;

public class Program {
    private Product[] products;
    private byte numOfProduct;
    private final byte MAX = 100;

    public Program() {
        products = new Product[MAX];
    }

    public void addProduct(Product product) {
        if (product == null || numOfProduct >= MAX) {
            return;
        }
        products[numOfProduct] = product;
        numOfProduct++;
        System.out.println("Product added successfully.");
    }

    public void displayProduct() {
        if (numOfProduct == 0) {
            System.out.println("Product empty !!!!");
            return;
        }

        for (int i = 0; i < numOfProduct; i++) {
            System.out.println(products[i]);
        }
    }

    public Product findProduct(int id) {
        for (int i = 0; i < numOfProduct; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Program p = new Program();
        Scanner sc = new Scanner(System.in);

        byte choice;

        do {
            System.out.println("1. Add Product ");
            System.out.println("2. Display Product ");
            System.out.println("3. Find Product ");
            System.out.println("4. Exit");

            System.out.println("Enter your choice: ");
            choice = sc.nextByte();

            switch (choice) {
                case 1:
                    System.out.println("Choose product type:");
                    System.out.println("1. Electronics");
                    System.out.println("2. Clothing");

                    byte type = sc.nextByte();
                    sc.nextLine();

                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    float price = sc.nextFloat();
                    sc.nextLine();

                    Product product = null;

                    if (type == 1) {
                        System.out.print("Brand: ");
                        String brand = sc.nextLine();

                        product = new Electronics(id, name, price, brand);
                    } else if (type == 2) {
                        System.out.print("Size: ");
                        String size = sc.nextLine();

                        product = new Clothing(id, name, price, size);
                    }

                    p.addProduct(product);
                    break;
                case 2:
                    p.displayProduct();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int searchId = sc.nextInt();

                    Product found = p.findProduct(searchId);

                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);
        sc.close();
    }
}
