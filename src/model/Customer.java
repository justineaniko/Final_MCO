package model;
import java.util.*;

/**
 * This class contains all information related to the shopping customer
 */
public class Customer {

    private final String name;
    private boolean hasDiscount = false;
    private boolean hasMembership = false;
    private MembershipAccount membershipInfo;
    private final Cart cart = new Cart();
    private int points = 0;
    private float total;
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Constructor for Customer
     */
    public Customer(String name, boolean hasMembership, boolean hasDiscount) {
        this.name = name;
        this.hasMembership = hasMembership;
        this.hasDiscount = hasDiscount;
        this.membershipInfo = new MembershipAccount(name);
    }

    /**
    addPoints updates the membership info for how many points were gained
    @int earned - total points gained
    @return no return, void
    */
    public void addPoints(int earned) {
        if (hasMembership) {
            membershipInfo.updatePoints(earned);
        }
    }

    /**
    usePoints lets the user use points for discounts
    @float amountDue total cost of all products purchased
    @returns how many points were used
    */
    public float usePoints(float amountDue) {
        if (points <= 0) {
            System.out.println("No points available.");
            return 0;
        }
        float usablePoints = Math.min(points, (int) amountDue);
        points -= (int) usablePoints;
        System.out.printf("Used" + (int) usablePoints + " points. Remaining points: " + points);
        return usablePoints;
    }

    /**
    addToCartFromShelf gets a product from a shelf and adds it into a cart
    @Shelf shelf - shelf information
    @String productName - the product the customer is trying to add
    @int quantity - how many will be bought
    @return no return, void
    */
    public void addToCartFromShelf(Shelf shelf, String productName, int quantity) {
        if (shelf == null || productName == null || quantity <= 0) {
            System.out.println("Invalid add-to-cart request.");
        }
        Product reserved = shelf.reserveForCart(productName, quantity);
        if (reserved != null) {
            cart.addItem(reserved, quantity);
            System.out.println(quantity + " x " + productName + " added to cart.");
        } else {
            System.out.println("Product not available or insufficient stock.");
        }
    }

    /**
    checkout contains all information for the purchasing of products
    @ConvenienceStore store - store information
    @boolean usePoints - if the user will use membership points or not
    @returns true if the checkout succeeded
    */ 
    public boolean checkout(ConvenienceStore store, boolean usePoints) {
        if (cart.isEmpty()) {
            System.out.println("Nothing to checkout.");
            return false;
        }

        if (!hasMembership) {
            System.out.println("Would you like to make a membership? ");
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("yes")) {
                hasMembership = true;
                membershipInfo = new MembershipAccount(name);
                membershipInfo.newMember(this);
            }
        }

        float subtotal = cart.getSubtotal();
        float essentialDiscount = 0;
        for (CartItem ci : cart.getItems()) {
            float line = ci.getLineTotal();
            if (ci.getProduct().isEssential()) {
                essentialDiscount += line * 0.05;
            }
        }

        float pointsDiscount = 0;
        if (usePoints && points > 0) {
            float amountAfterEssentials = Math.max(0, subtotal - essentialDiscount);
            pointsDiscount = usePoints(amountAfterEssentials);
        }

        float totalDiscount = essentialDiscount + pointsDiscount;
        total = Math.max(0, subtotal - totalDiscount);
        if (!hasDiscount){
            float vat = (float) (subtotal * 0.12);
            total = subtotal + vat; 
        }

        boolean loopBreak = false;
        while (loopBreak == false) {
            System.out.println("Are you using cash or card?");
            String validation = scanner.nextLine();
            if (validation.equalsIgnoreCase("cash")) {
                System.out.println("How much is your cash?");
                float balance = getFloatInput();
                if (paymentMethod(balance, total)) {
                    loopBreak = true;
                }
            } else if (validation.equalsIgnoreCase("card")) {
                System.out.println("What is your card number?");
                int cardNumber = getIntInput();
                System.out.println("How much is your balance?");
                float balance = getFloatInput();
                if (paymentMethod(balance, total, cardNumber)) {
                    loopBreak = true;
                }
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }

        int earned = (int) (total / 50);
        addPoints(earned);

        // Ask store to record the sale (save receipt, etc.)
        store.saveTransaction(cart, subtotal, totalDiscount, total, this);

        // Clear cart after successful checkout
        cart.clear();
        System.out.println("Checkout complete. Thank you, come again!");
        return true;
    }

    /**
    paymentMethod is an overloaded function that gets whether a user is paying with card or cash
    @float balance - how much cash, or credit, was given
    @float total - how much is the total cost of items
    @return true if payment was successful
    */
    public boolean paymentMethod(float balance, float total) {
        boolean paymentProcessed = false;
        if (balance < total) {
            System.out.println("Not enough cash, please try again");
        } else {
            System.out.println("Payment accepted, thank you!");
            paymentProcessed = true;
        }
        return paymentProcessed;
    }

    /**
    paymentMethod is an overloaded function that gets whether a user is paying with card or cash
    @float balance - how much cash, or credit, was given
    @float total - how much is the total cost of items
    @int cardNumber - the card number if the user is paying with card
    @return true if payment was successful
    */
    public boolean paymentMethod(float balance, float total, int cardNumber) {
        boolean paymentProcessed = false;
        if (balance < total) {
            System.out.println("Not enough balance in card, please try again");
        } else {
            System.out.println("Payment accepted, thank you!");
            paymentProcessed = true;
        }
        return paymentProcessed;
    }

    /**
    getIntInput clears whitespaces from integer inputs
    @return integer without whitespace
    */
    private static int getIntInput() {
        while(true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter digits only.");
            }
        }
    }

    /**
    getFloatInput clears whitespaces from Float inputs
    @return float without whitespace
    */
    private static float getFloatInput() {
         while(true) {
            try {
                String input = scanner.nextLine();
                return Float.parseFloat(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter digits only (e.g., 12.50).");
            }
        }
    }

    // getters

    /**
    getter method
    */
    public String getName() { return name;}
    /**
    getter method
    */
    public boolean hasMembership() { return hasMembership; }
    /**
    getter method
    */
    public boolean getDiscount() { return hasDiscount; }
    /**
    getter method
    */
    public Cart getCart() { return cart; }
}
