package Exception;
import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        ProductManagement pm = new ProductManagement();

        Scanner sc = new Scanner(System.in);
        byte choice;

        do{
            System.out.println("1. Add Product ");
            System.out.println("2. Retrieve Product ");
            System.out.println("3. Update Product Quantity ");
            System.out.println("4. Exit ");

            System.out.println("Enter your choice: ");
            choice = sc.nextByte();

            try{
                switch (choice){
                    case 1:
                        System.out.println("Enter Product ID");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.println("Enter price: ");
                        double price = sc.nextDouble();

                        System.out.println("Enter Product Quantity: ");
                        int pQuantity = sc.nextInt();

                        Product product = new Product(id,name,price,pQuantity);
                        pm.addProduct(product);
                        break;

                    case 2:
                        System.out.println("Enter Product ID");
                        int sID = sc.nextInt();

                        Product sProduct = pm.getProductByID(sID);
                        sProduct.displayProductInfo();
                        break;

                    case 3:
                        System.out.println("Enter Product ID");
                        int uID = sc.nextInt();

                        System.out.println("Enter Product Quantity: ");
                        int qProduct = sc.nextInt();

                        pm.updateProductQuantity(uID,qProduct);
                        break;

                    case 4:
                        System.out.println("Exiting program...");
                        break;
                }
            }catch (ProductNotFoundException | IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }while (choice !=4);
        sc.close();
    }
}
