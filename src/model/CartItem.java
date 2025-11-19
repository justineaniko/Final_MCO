package model;
/**
 * This class contains all information related to the items in a shopping cart
 */
public class CartItem {

    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
    toString displays what you put in the cart
    @return string of the full print information
    */
    @Override
    public String toString() {
        return product.getProductName() + "x" + quantity + " = PHP " + String.format("%.2f", getLineTotal());
    }

    /**
    getter method
    */
    public Product getProduct() {
        return product;
    }

    /**
    getter method
    */
    public int getQuantity() {
        return quantity;
    }

    /**
    getter method
    */
    public float getLineTotal() {
        return product.getPrice() * quantity;
    }

    /**
    adds n to quantity
    */
    public void addQuantity(int n) {
        quantity += n;
    }
}