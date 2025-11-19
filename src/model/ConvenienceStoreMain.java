package model;
import java.util.*;
import view.MainView;

/**
 * Convenience Store Simulation - CCPROG3 MCO
 *
 * References:
 * 1.	GeeksforGeeks. (2025, August 29). Different ways of reading a text file in Java. https://www.geeksforgeeks.org/java/different-ways-reading-text-file-java/  ￼
 * 2.	W3Schools. (n.d.). Java – Create files. https://www.w3schools.com/java/java_files_create.asp  ￼
 * 3.	W3Schools. (n.d.). Java string trim() method. https://www.w3schools.com/java/ref_string_trim.asp  ￼
 * 4.	W3Schools. (n.d.). Java – Read files. https://www.w3schools.com/java/java_files_read.asp  ￼
 * 5.	Stack Overflow. (2010, January 14). How to clear the console using Java? https://stackoverflow.com/questions/2979383/how-to-clear-the-console-using-java  ￼
 * 
 * This file defines the main logic for customer and employee access
 * in the Major Savings Po! convenience store.
 * @authors Justine Aniko Po Major, Ryce Gabriel Po Major
 * @version 2.0
 * @since October 2025
 */
public class ConvenienceStoreMain {


    private static String sInput;
    private static int iInput;
    private static final String PASSCODE = "PoMajor24"; //set password for now
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new MainView();
        /* add to employee panel
        if (sInput.equals(PASSCODE)) { //employee option
            ConvenienceStore storeEmployee = new ConvenienceStore();
            boolean employeeBreak = false;
            while (employeeBreak == false) {
                System.out.println("What would you like to do?");
                System.out.println("1: Add To Inventory");
                System.out.println("2: View Inventory");
                System.out.println("3: Update Product Quantity");
                System.out.println("4: Load Transactions");
                System.out.println("5: Check Low Stock");
                System.out.println("6: Quit Options");
                iInput = getIntInput();
                switch (iInput) {
                    case 1: //add to inventory
                        System.out.println("What category does it belong to?\n1: Food\n2: Beverage\n3: Toiletries\n4: Cleaning Products\n5: Medications");
                        int categoryNumber = getIntInput() - 1;
                        System.out.println("What product would you like to add?");
                        String productName = sc.nextLine();
                        System.out.println("How much does the product cost?");
                        float price = getFloatInput();
                        System.out.println("How many does the store have in stock?");
                        int stockQuantity = getIntInput();
                        System.out.println("Is this an essential item?");
                        boolean isEssential = getYesNoInput();
                        storeEmployee.getShelf().get(categoryNumber).addProduct(productName, price, stockQuantity, isEssential);
                        storeEmployee.saveInventoryToFile();
                        break;
                    case 2: //view inventory
                        storeEmployee.displayAllProduct();
                        break;

                    case 3: //update product quantity
                        boolean breakLoop = false;
                        System.out.println("What category does it belong to?\n1: Food\n2: Beverage\n3: Toiletries\n4: Cleaning Products\n5: Medications");
                        categoryNumber = getIntInput() - 1;
                        System.out.println("What product are you looking for?");
                        productName = sc.nextLine();
                        for (int i = 0; i <= storeEmployee.getShelf().size() && breakLoop == false; i++) {
                            if (storeEmployee.getShelf().get(categoryNumber).getInventory().get(i).getProductName().equalsIgnoreCase(productName)) {
                                System.out.println("How many are you adding?");
                                int increase = getIntInput();
                                storeEmployee.getShelf().get(categoryNumber).getInventory().get(i).increaseStock(increase);
                                breakLoop = true;
                            }
                        }
                        if (breakLoop == false) {
                            System.out.println("Item not found.");
                        }
                        storeEmployee.saveInventoryToFile();
                        break;

                    case 4: //load all transactions
                        storeEmployee.loadTransaction();
                        break;

                    case 5: // check low stock
                        storeEmployee.checkAllShelvesLowStock();
                        break;
                    case 6: // end loop
                        employeeBreak = true;
                        break;
                }
            }
            System.out.println("Thank you for your service, employee!");

         */
        /* implement under customer panel
        } else if (sInput.isEmpty()) { //customer option
            Boolean loopBreak = false, memberValidation = false, discountValidation = false, usePoints = false;
            String memberResponse, discountResponse;
            ConvenienceStore customerStore = new ConvenienceStore();
            System.out.println("Hi There! May I ask for your name?");
            String customerName = sc.nextLine();
            MembershipAccount member = new MembershipAccount(customerName);
            System.out.println("Are you a store member?");
            while (!loopBreak) {
                memberResponse = sc.nextLine();
                if (memberResponse.equalsIgnoreCase("yes")) {
                    boolean exit = false;
                    System.out.println("Please enter your Membership ID number (if you would like to exit, please enter '1'): ");
                    while (exit == false) {
                        int membershipID = sc.nextInt();
                        member.findMember(membershipID);
                        if (membershipID == 1) {
                            exit = true;
                        } else {
                            if (!member.findMember(membershipID)) {
                                System.out.println("Membership ID not found. Try again (if you would like to exit, please enter '1')");
                            } else {
                                System.out.println("Your membership has been found!");
                                exit = true;
                            }
                        }

                    }
                    memberValidation = true;
                    loopBreak = true;
                } else if (memberResponse.equalsIgnoreCase("no")) {
                    loopBreak = true;
                } else {
                    System.out.println("Invalid input. Please try again.");
                }
            }
            loopBreak = false;
            System.out.println("Are you a Senior Citizen or PWD card holder?");
            while (!loopBreak) {
                discountResponse = sc.nextLine();
                if (discountResponse.equalsIgnoreCase("yes")) {
                    discountValidation = true;
                    loopBreak = true;
                } else if (discountResponse.equalsIgnoreCase("no")) {
                    loopBreak = true;
                } else {
                    System.out.println("Invalid input. Please try again.");
                }
            }
            loopBreak = false;
            Customer customer = new Customer(customerName, memberValidation, discountValidation);

            if (memberValidation == true) {
                System.out.println("Welcome back " + customerName + "!");
                while (loopBreak == false) {
                    customerStore.displayAllProduct();
                    System.out.println("What item would you like to add?\nIf you are done shopping, please type 'Done'.");
                    String response = sc.nextLine();
                    if (response.equalsIgnoreCase("done")) {
                        loopBreak = true;
                    } else {
                        System.out.println("How many items are you purchasing for this product?");
                        int quantity = getIntInput();
                        System.out.println("What category are you getting from? \n1: Food\n2: Beverage\n3: Toiletries\n4: Cleaning Products\n5: Medications");
                        int category = getIntInput() - 1;
                        customer.addToCartFromShelf(customerStore.getShelf().get(category), response, quantity);
                    }
                }
                loopBreak = false;
                while (loopBreak == false) {
                    System.out.println("Would you like to use your available points?");
                    String validation = sc.nextLine();
                    if (validation.equalsIgnoreCase("yes")) {
                        usePoints = true;
                        loopBreak = true;
                    } else if (validation.equalsIgnoreCase("no")) {
                        loopBreak = true;
                    } else {
                        System.out.println("Invalid input. Please try again.");
                    }
                }
                customer.checkout(customerStore, usePoints);

            } else {
                System.out.println("Welcome " + customerName + "!");
                while (loopBreak == false) {
                    customerStore.displayAllProduct();
                    System.out.println("What item would you like to add?\nIf you are done shopping, please type 'Done'.");
                    String response = sc.nextLine();
                    if (response.equalsIgnoreCase("done")) {
                        loopBreak = true;
                    } else {
                        System.out.println("How many items are you purchasing for this product?");
                        int quantity = getIntInput();
                        System.out.println("What category are you getting from? \n1: Food\n2: Beverage\n3: Toiletries\n4: Cleaning Products\n5: Medications");
                        int category = getIntInput() - 1;
                        customer.addToCartFromShelf(customerStore.getShelf().get(category), response, quantity);
                    }
                }
                loopBreak = false;
                while (loopBreak == false) {
                    System.out.println("Would you like to use your available points?");
                    String validation = sc.nextLine();
                    if (validation.equalsIgnoreCase("yes")) {
                        usePoints = true;
                        loopBreak = true;
                    } else if (validation.equalsIgnoreCase("no")) {
                        loopBreak = true;
                    } else {
                        System.out.println("Invalid input. Please try again.");
                    }
                }
                customer.checkout(customerStore, usePoints);
            }
            customerStore.saveInventoryToFile();
        }

         */
    }


    /**
    getIntInput clears whitespaces from integer inputs
    @return integer without whitespace
    */
    private static int getIntInput() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter digits only.");
            }
        }
    }

    /**
    getFloatInput clears whitespaces from float inputs
    @return float without whitespace
    */
    private static float getFloatInput() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Float.parseFloat(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter digits only (e.g., 12.50).");
            }
        }
    }

    /**
    getYesNoInput gets a yes or no input and converts it into boolean
    @return boolean equivalent of yes/no
    */
    private static boolean getYesNoInput() {
        while (true) {
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("yes") || input.equals("y")) {
                return true;
            } else if (input.equals("no") || input.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }
    }

    /**
    clears screen
    */
    public static void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}
