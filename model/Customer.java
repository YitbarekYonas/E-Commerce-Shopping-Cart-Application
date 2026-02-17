package ecommerce.model;

/**
 * Represents a customer in the system
 * Demonstrates inheritance from User base class
 */
public class Customer extends User {
    private String shippingAddress;
    private String billingAddress;
    private double walletBalance;

    public Customer(String userId, String email, String password,
                    String firstName, String lastName, String phone,
                    String shippingAddress, String billingAddress) {
        super(userId, email, password, firstName, lastName, phone);
        this.shippingAddress = shippingAddress;
        this.billingAddress = billingAddress;
        this.walletBalance = 0.0;
    }

    // Getters
    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getBillingAddress() {
        return billingAddress;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    // Setters
    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setBillingAddress(String billingAddress) {
        this.billingAddress = billingAddress;
    }

    /**
     * Adds money to customer's wallet
     * @param amount Amount to add
     */
    public void addToWallet(double amount) {
        if (amount > 0) {
            walletBalance += amount;
        }
    }

    /**
     * Deducts money from customer's wallet
     * @param amount Amount to deduct
     * @return true if successful, false if insufficient balance
     */
    public boolean deductFromWallet(double amount) {
        if (amount > 0 && walletBalance >= amount) {
            walletBalance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }

    @Override
    public String toString() {
        return String.format("Customer[ID=%s, Name=%s, Email=%s, Balance=$%.2f]",
                getUserId(), getFullName(), getEmail(), walletBalance);
    }
}
