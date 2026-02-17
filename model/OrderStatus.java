package ecommerce.model;

/**
 * Enum representing order status
 * Demonstrates use of enums for type safety
 */
public enum OrderStatus {
    PENDING("Order placed, awaiting confirmation"),
    CONFIRMED("Order confirmed, being processed"),
    SHIPPED("Order shipped, in transit"),
    DELIVERED("Order delivered successfully"),
    CANCELLED("Order cancelled");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name() + ": " + description;
    }
}
