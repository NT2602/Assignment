package Exception;

public class ProductManagement {
    private Product[] products = new Product[10];
    private int productCount = 0;

    public void addProduct(Product product) throws IllegalArgumentException{
        if(productCount >= 10){
            System.out.println("Product Full ");
            return;
        }
        for(int i = 0; i< productCount; i++){
            if(products[i].getProductID() == product.getProductID()){
                throw  new IllegalArgumentException("Product ID already exit");
            }
        }
        products[productCount]=product;
        productCount ++;
        System.out.println("Product added successfully");
    }

    public Product getProductByID(int productID) throws ProductNotFoundException{
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID() == productID) {
                return products[i];
            }
        }

        throw new ProductNotFoundException(
                "Product with ID " + productID + " not found.");
    }

    public void updateProductQuantity(int productID, int newQuantity) throws ProductNotFoundException{
        if (newQuantity < 0) {
            throw new IllegalArgumentException(
                    "Price and quantity must be non-negative.");
        }

        Product product = getProductByID(productID);
        product.setQuantityInStock(newQuantity);

        System.out.println("Quantity updated successfully.");
    }
}
