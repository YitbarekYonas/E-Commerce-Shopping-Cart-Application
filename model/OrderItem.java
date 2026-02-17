package ecommerce.model;

/**
 * Represents an item in an order
 */
public class OrderItem {
    private Product product;
    private int quantity;
    private double priceAtPurchase;

    public OrderItem(Product product, int quantity, double priceAtPurchase) {
        this.product = product;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPriceAtPurchase() {
        return priceAtPurchase;
    }

    public double getTotalPrice() {
        return priceAtPurchase * quantity;
    }

    @Override
    public String toString() {
        return String.format("OrderItem[Product=%s, Quantity=%d, Price=$%.2f, Total=$%.2f]",
                product.getName(), quantity, priceAtPurchase, getTotalPrice());
    }
}
