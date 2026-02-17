package ecommerce.model;

/**
 * Represents an item in the shopping cart
 */
public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getters
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    // Setters
    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    /**
     * Increases quantity by specified amount
     * @param amount Amount to add
     */
    public void increaseQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }

    /**
     * Decreases quantity by specified amount
     * @param amount Amount to reduce
     * @return true if successful, false if would result in zero or negative
     */
    public boolean decreaseQuantity(int amount) {
        if (amount > 0 && this.quantity > amount) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }

    /**
     * Calculates total price for this cart item
     * @return Total price (price * quantity)
     */
    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    /**
     * Checks if requested quantity is available in stock
     * @return true if available
     */
    public boolean isAvailable() {
        return product.isAvailable(quantity);
    }

    @Override
    public String toString() {
        return String.format("CartItem[Product=%s, Quantity=%d, Total=$%.2f]",
                product.getName(), quantity, getTotalPrice());
    }
}
