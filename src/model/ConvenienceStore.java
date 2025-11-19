package model;
import java.util.*;
import java.io.*;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;

/**
 * This class contains all information related to the convenience store
 */
public class ConvenienceStore {

    private final ArrayList<Shelf> shelves;

    private final Set<String> knownCategories = new HashSet<>(Arrays.asList(
        "Food", "Beverages", "Toiletries", "Cleaning Products", "Medications"
    ));
    
    /**
     * constructor for ConvenienceStore
     */
    public ConvenienceStore() {
        this.shelves = new ArrayList<>();
        loadInventoryFromFile();
    }

    /**
    loadInventoryFromFile gets all information in inventory.txt for the shelves
    @return no return, void
    */
    private void loadInventoryFromFile() {
        File inventoryFile = new File("inventory.txt");
        /* test print statement
        System.out.println("\nloading inventory from inventory.txt");
        */
        
        Shelf currentShelf = null;
        int lineNum = 0;

        try (Scanner readFile = new Scanner(inventoryFile)) {
            while (readFile.hasNextLine()) {
                lineNum++;
                String line = readFile.nextLine().trim();
                
                if (line.isEmpty()) continue;
                if (knownCategories.contains(line)) { // checks if the read line is part of the categories
                    currentShelf = new Shelf(line);
                    this.shelves.add(currentShelf); 
                    /* test print statement
                    System.out.println("Found category: " + line);
                    */
                } 
                else {
                    if (currentShelf == null) {
                        System.out.println("Error: Found product at line " + lineNum + " before any category. Skipping.");
                        continue;
                    }

                    String productName = line;
                    try { // gets the next 3 lines for product info
                        String priceStr = readFile.nextLine().trim();
                        lineNum++;
                        String stockStr = readFile.nextLine().trim();
                        lineNum++;
                        String essentialStr = readFile.nextLine().trim();
                        lineNum++;
                        float price = Float.parseFloat(priceStr);
                        int stock = Integer.parseInt(stockStr);
                        boolean essential = Boolean.parseBoolean(essentialStr);
                        
                        currentShelf.addProduct(productName, price, stock, essential);
                        /* test print statement
                        System.out.println("  Added product: " + productName + " to " + currentShelf.getCategory());
                        */
                    } catch (Exception e) {
                        System.out.println("Error parsing product data for '" + productName + "' at line " + lineNum);
                        currentShelf = null; 
                    }
                }
            }
            /* test print statement
            System.out.println("Inventory loading complete.");
            */
        } catch (FileNotFoundException e) {
            System.out.println("No inventory.txt file found. Starting with empty inventory.");
        }
    }


    /**
    saveInventoryToFile updates inventory.txt for any updates to products
    @return no return, void
    */
    public void saveInventoryToFile() {
        //System.out.println("\nSaving inventory to inventory.txt");
        try (FileWriter writer = new FileWriter("inventory.txt")) {
            for (Shelf s : shelves) {
                writer.write(s.getCategory() + '\n'); 
                for (Product p : s.getInventory()) {
                    writer.write(p.getProductName() + '\n');
                    writer.write(p.getPrice() + "\n");
                    writer.write(p.getStock() + "\n");
                    writer.write(p.isEssential() + "\n");
                }
            }
            //System.out.println("Inventory saved successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while saving inventory.");
            e.printStackTrace();
        }
    }

    /**
    findShelf returns a shelf with a specified category
    @String categoryName - name of the shelf you're looking for
    @return shelf with the given category
    */
    public Shelf findShelf(String categoryName) {
        for(Shelf s : shelves) {
            if (s.getCategory().equalsIgnoreCase(categoryName)) {
                return s;
            }
        }
        return null;
    }

    /**
    saveTransaction writes a transaction to transactions.txt
    @Cart cart - full list of cart
    @float subtotal - price of all items before discounts or tax
    @float discount - discount, if any. 0 if none.
    @float total - total price of all items after all calculations
    @Customer customer - Customer information for name, discounts, etc.
    @return no return, void
    */
    public void saveTransaction(Cart cart, float subtotal, float discount, float total, Customer customer) {
        try (FileWriter receipt = new FileWriter("transactions.txt", true)) {
            String receiptText = cart.buildReceipt(customer.getName(), subtotal, discount, total, customer.getDiscount());
            receipt.write(receiptText);
            receipt.write("\n====================\n\n");
            System.out.println("Transaction saved.");
        } catch (IOException e) {
            System.out.println("An error occurred saving the transaction.");
            e.printStackTrace();
        }
    }

    /**
    loadTransaction prints all transactions in transactions.txt
    @return no return, void
    */
    public void loadTransaction() {
        System.out.println("\n--- ALL TRANSACTIONS ---");
        File receipt = new File("transactions.txt");
        try (Scanner readFile = new Scanner(receipt)) {
            while (readFile.hasNextLine()) {
                String data = readFile.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No transactions found.");
        }
        System.out.println("--- End of Transactions ---");
    }

    /**
    displayAllProduct prints all products in all shelves
    @return no return, void
    */
    public void displayAllProduct() {
        for(int i = 0; i < 5; i++)
        {
            shelves.get(i).displayProducts();
        }
    }

    /**
    checkAllShelvesLowStock checks to see if a shelf has any low stocks
    @return no return, void
    */
    public void checkAllShelvesLowStock() {
        for (Shelf shelf : shelves) {
            shelf.flagLowStock();
        }
    }

    /**
     * Getter for shelves
     */
    public ArrayList<Shelf> getShelf () {return shelves;}
}