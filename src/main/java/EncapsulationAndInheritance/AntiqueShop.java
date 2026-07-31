package EncapsulationAndInheritance;

import java.util.Scanner;

public class AntiqueShop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ItemList itemList = new ItemList();

        byte choice = 0;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Vase");
            System.out.println("2. Add Statue");
            System.out.println("3. Add Painting");
            System.out.println("4. Display all items");
            System.out.println("5. Find Item By The Creator");
            System.out.println("6. Display By Type");
            System.out.println("7. Exit");

            System.out.print("Choose: ");
            choice = sc.nextByte();

            switch (choice) {

                case 1:
                    Vase vase = new Vase();
                    vase.input();
                    itemList.addItem(vase);
                    break;

                case 2:
                    Statue statue = new Statue();
                    statue.input();
                    itemList.addItem(statue);
                    break;

                case 3:
                    Painting painting = new Painting();
                    painting.input();
                    itemList.addItem(painting);
                    break;

                case 4:
                    itemList.displayAll();
                    break;

                case 5:
                    System.out.print("Enter creator: ");
                    String creator = sc.nextLine();

                    Item found = itemList.findItem(creator);

                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter type (Vase/Statue/Painting): ");
                    String type = sc.nextLine();

                    itemList.displayItemByType(type);
                    break;

                case 7:
                    System.out.println("Exit!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice <= 6);
    }
}
