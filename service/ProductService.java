package ecommerce.service;

import ecommerce.model.*;
import ecommerce.util.DatabaseSimulator;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for product management
 * Demonstrates business logic separation
 */
public class ProductService {
    private DatabaseSimulator database;

    public ProductService(DatabaseSimulator database) {
        this.database = database;
    }

    /**
     * Gets all active products
     */
    public List<Product> getAllProducts() {
        return database.getAllProducts().stream()
                .filter(Product::isActive)
                .collect(Collectors.toList());
    }

    /**
     * Gets product by ID
     */
    public Optional<Product> getProductById(String productId) {
        return database.getAllProducts().stream()
                .filter(p -> p.getProductId().equals(productId) && p.isActive())
                .findFirst();
    }

    /**
     * Gets products by category
     */
    public List<Product> getProductsByCategory(String categoryId) {
        return database.getAllProducts().stream()
                .filter(p -> p.getCategory().getCategoryId().equals(categoryId) && p.isActive())
                .collect(Collectors.toList());
    }

    /**
     * Searches products by name
     */
    public List<Product> searchProducts(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return database.getAllProducts().stream()
                .filter(p -> p.isActive() &&
                        (p.getName().toLowerCase().contains(lowerKeyword) ||
                         p.getDescription().toLowerCase().contains(lowerKeyword)))
                .collect(Collectors.toList());
    }

    /**
     * Adds a new product (Admin only)
     */
    public boolean addProduct(Product product) {
        return database.addProduct(product);
    }

    /**
     * Updates product details (Admin only)
     */
    public boolean updateProduct(Product product) {
        Optional<Product> existing = getProductById(product.getProductId());
        if (existing.isPresent()) {
            return database.updateProduct(product);
        }
        return false;
    }

    /**
     * Deletes a product (soft delete)
     */
    public boolean deleteProduct(String productId) {
        Optional<Product> product = getProductById(productId);
        if (product.isPresent()) {
            product.get().setActive(false);
            return true;
        }
        return false;
    }

    /**
     * Gets all categories
     */
    public List<Category> getAllCategories() {
        return database.getAllCategories();
    }

    /**
     * Gets category by ID
     */
    public Optional<Category> getCategoryById(String categoryId) {
        return database.getAllCategories().stream()
                .filter(c -> c.getCategoryId().equals(categoryId))
                .findFirst();
    }

    /**
     * Adds a new category
     */
    public boolean addCategory(Category category) {
        return database.addCategory(category);
    }

    /**
     * Gets low stock products (stock < 10)
     */
    public List<Product> getLowStockProducts() {
        return database.getAllProducts().stream()
                .filter(p -> p.isActive() && p.getStockQuantity() < 10)
                .collect(Collectors.toList());
    }
}
