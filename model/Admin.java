package ecommerce.model;

/**
 * Represents an admin user in the system
 * Demonstrates inheritance from User base class
 */
public class Admin extends User {
    private String department;
    private int accessLevel;

    public Admin(String userId, String email, String password,
                 String firstName, String lastName, String phone,
                 String department, int accessLevel) {
        super(userId, email, password, firstName, lastName, phone);
        this.department = department;
        this.accessLevel = accessLevel;
    }

    // Getters
    public String getDepartment() {
        return department;
    }

    public int getAccessLevel() {
        return accessLevel;
    }

    // Setters
    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAccessLevel(int accessLevel) {
        this.accessLevel = accessLevel;
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    /**
     * Checks if admin has sufficient access level
     * @param requiredLevel Required access level
     * @return true if authorized
     */
    public boolean hasAccess(int requiredLevel) {
        return accessLevel >= requiredLevel;
    }

    @Override
    public String toString() {
        return String.format("Admin[ID=%s, Name=%s, Department=%s, Level=%d]",
                getUserId(), getFullName(), department, accessLevel);
    }
}
