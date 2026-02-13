package service;

import model.CartItem;
import model.Product;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InventoryManager {
    private final Map<String, Product> productCatalog = new ConcurrentHashMap<>();

    public void addProduct(Product product) {
        productCatalog.put(product.getId(), product);
    }

    public Product getProduct(String id) {
        return productCatalog.get(id);
    }

    public List<Product> getAllProducts() {
        return List.copyOf(productCatalog.values());
    }

    public boolean hasStock(String productId, int requestedQuantity) {
        Product product = productCatalog.get(productId);
        return product != null && product.getStockQuantity() >= requestedQuantity;
    }

    public synchronized boolean reduceStock(List<CartItem> items) {
        // Check first
        for (CartItem item : items) {
            Product product = productCatalog.get(item.getProduct().getId());
            if (product == null || product.getStockQuantity() < item.getQuantity()) {
                return false; // insufficient stock
            }
        }
        // Reduce
        for (CartItem item : items) {
            Product product = productCatalog.get(item.getProduct().getId());
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
        }
        return true;
    }
}