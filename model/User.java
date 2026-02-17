package ecommerce.model;

import java.util.Date;

/**
 * Abstract base class for all users in the system
 * Demonstrates abstraction and inheritance
 */
public abstract class User {
    private String userId;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phone;
    private Date registeredDate;
    private boolean isActive;

    public User(String userId, String email, String password, 
                String firstName, String lastName, String phone) {
        this.userId = userId;
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.registeredDate = new Date();
        this.isActive = true;
    }

    // Getters
    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getPhone() {
        return phone;
    }

    public Date getRegisteredDate() {
        return registeredDate;
    }

    public boolean isActive() {
        return isActive;
    }

    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Abstract method to get user role
     * Must be implemented by subclasses
     */
    public abstract String getRole();

    /**
     * Validates user password
     * @param password Password to check
     * @return true if password matches
     */
    public boolean validatePassword(String password) {
        return this.password.equals(password);
    }

    @Override
    public String toString() {
        return String.format("User[ID=%s, Name=%s, Email=%s, Role=%s]",
                userId, getFullName(), email, getRole());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return userId.equals(user.userId);
    }

    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
