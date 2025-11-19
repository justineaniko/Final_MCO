package model;
import java.util.*;

/**
 * This class contains all information related to the shelves that hold products
 */
public class Shelf {
    private String category;
    private ArrayList<Product> inventory;

    /**
    Constructor for Shelf
    */
    public Shelf(String category){
        this.category = category;
        this.inventory = new ArrayList<>();
    }

    /**
    getter method for inventory
    */
    public ArrayList<Product> getInventory() { return inventory; }
    /**
    getter method for category
    */
    public String getCategory() { return category;}
    
    /**
    addProduct adds a new product to the shelf
    @String productName - name of the product
    @float price - price of the product
    @int stockQuantity - how many are to be added
    @boolean isEssential - if the product is essential
    @return no return, void
    */
    public void addProduct(String productName, float price, int stockQuantity, boolean isEssential) {
        Product newProduct = new Product(productName, price, stockQuantity, isEssential);
        inventory.add(newProduct);
    }

    /**
    findProduct finds a given product
    @String productName - name of the product to be found
    @return the found product
    */
    public Product findProduct(String productName) {
        if (inventory == null) return null;
        
        for (Product product : inventory) {
            if (product.getProductName().equalsIgnoreCase(productName)) {
                return product;
            }
        }
        return null;
    }

    /**
    reserveForCart gets a product to be added to customer's cart
    @String name - the product name
    @int quantity - how many are to be reserved
    @return Product that is reserved
    */
    public Product reserveForCart(String name, int quantity) {
        Product p = findProduct(name);
        if (p == null) {
            System.out.println("Product not found on shelf.");
            return null;
        }
        else{
            if (p.getStock() >= quantity) {
                p.reduceStock(quantity);
                return p;
            } else {
                System.out.println("Insufficient stock for " + p.getProductName());
                return null;
            }
        }
    }

    /**
    displayProducts displays all products on this shelf
    @return no return, void
    */
    public void displayProducts() {
        System.out.println("\n--- Category: " + category + " ---");
        if (inventory == null || inventory.isEmpty()) {
            System.out.println("    No products on this shelf.");
        }
        else {
            for (Product p : inventory) {
                System.out.println(p.getProductName() + ", ₱" + p.getPrice() + ", " + p.getStock() + " available");
            }
        }
    }

    /**
    setCategory is a setter for category
    @return no return, void
    */
    public void setCategory(String category){
        this.category = category;
    }

    /**
    flagLowStock prints if any product in this shelf is low in stock
    @return no return, void
    */
    public void flagLowStock() {
        int threshold = 4;
        boolean foundLowStock = false;

        for (Product product : inventory) {
            if (product.getStock() <= threshold) {
                if (!foundLowStock) {
                    System.out.println("\nLow stock items in category: " + category);
                    foundLowStock = true;
                }
                System.out.println("- " + product.getProductName() 
                                + " | Quantity left: " + product.getStock());
            }
        }

        if (!foundLowStock) {
            System.out.println("All items in " + category + " shelf are sufficiently stocked.");
        }
    }
}

