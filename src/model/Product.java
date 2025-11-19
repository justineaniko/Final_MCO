package model;
/**
 * This class contains all information related to a product
 */
public class Product {

    private final String productName;
    private final float price;
    private int stockQuantity;
    private boolean isEssential;

    /**
    Constructor for Product
    */
    public Product(String productName, float price, int stockQuantity, boolean isEssential) {
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.isEssential = isEssential;
    }

    /**
    increaseStock increases a stock by a given number
    @int n - how much to be increased by
    @return no return, void
    */
    public void increaseStock(int n) {
        if (n > 0) {
            stockQuantity += n;
    
        }
    }

    /**
    reduceStock reduces a stock by a given number
    @int n - how much to be reduced by
    @return no return, void
    */
    public void reduceStock(int n) {
        if (n > 0 && stockQuantity >= n) {
            stockQuantity -= n;
    
        }
    }

    /**
    getter method
    */
    public String getProductName() {return productName;}
    /**
    getter method
    */
    public float getPrice() {return price;}
    /**
    getter method
    */
    public int getStock() {return stockQuantity;}
    /**
    getter method
    */
    public boolean isEssential() {return isEssential;}
}