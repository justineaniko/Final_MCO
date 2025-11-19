package model;
import java.util.*;

/**
 * This class contains all information related to a shopping cart
 */
public class Cart {

    private final ArrayList<CartItem> items = new ArrayList<>();

    /**
    addItem adds an item into a CartItem object
    @Product p - product information
    @int quantity - number of items being added
    @return no return, void function
    */
    public void addItem(Product p, int quantity) {
        if (p == null || quantity < 1) {
        }
        else {
            for (CartItem ci : items) {
                if (ci.getProduct().getProductName().equalsIgnoreCase(p.getProductName())) {
                    ci.addQuantity(quantity);
                }
            }
        }
        items.add(new CartItem(p, quantity));
    }

    /* This has been commented out because remove from cart has not yet been implemented
    public boolean removeItem(String productName, int quantity) {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return false;
        } else {
            for (int i = 0; i < items.size(); i++) {
                CartItem ci = items.get(i);
                if (ci.getProduct().getProductName().equalsIgnoreCase(productName)) {
                    if (quantity >= ci.getQuantity()) {
                        items.remove(i);
                        System.out.println("Removed " + productName + " from cart.");
                    } else {
                        ci.addQuantity(-quantity);
                        System.out.println("Reduced " + productName + " by " + quantity + ".");
                    }
                    return true;
                }
            }
            System.out.println("Item not found in cart.");
            return false;
        }
    }
    */

    /**
    getSubtotal adds the base cost of all items
    @return final sub-total price
    */
    public float getSubtotal() {
        float sum = 0;
        for (CartItem ci : items) {
            sum += ci.getLineTotal();
        }
        return sum;
    }

    /**
    buildReceipt makes the receipt that will be used for the text file and display
    @String customerName - name of the customer
    @float subtotal - price of all items before discounts or tax
    @float discount - discount, if any. 0 if none.
    @float total - total price of all items after all calculations
    @boolean hasDiscount - says if customer has a discount
    @return string of the entire receipt block
    */
    public String buildReceipt(String customerName, float subtotal, float discount, float total, boolean hasDiscount) {
        StringBuilder sb = new StringBuilder();
        float vat = 0;
        sb.append("=== RECEIPT ===\n");
        sb.append("Customer: ").append(customerName).append("\n\n");
        for (CartItem ci : items) {
            sb.append(ci).append("\n");
        }
        sb.append(String.format("\nSubtotal: ₱%.2f%n", subtotal));
        if (!hasDiscount)
            vat = (float) (subtotal * 0.12);
        if (discount > 0) {
            sb.append(String.format("Discount: -₱%.2f%n", discount));
        }
        sb.append(String.format("VAT: ₱%.2f%n", vat));
        sb.append(String.format("TOTAL: ₱%.2f%n", total));
        System.out.println(sb);
        return sb.toString();
    }

    /**
    getter method
    */
    public boolean isEmpty() {return items.isEmpty();}
    /**
    getter method
    */
    public ArrayList<CartItem> getItems() {return items;}
    /**
    clears items
    */
    public void clear() {
        items.clear();
    }
}
