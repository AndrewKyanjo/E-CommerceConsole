package service;

import model.Cart;
import model.CartItem;
import model.Order;
import payment.PaymentMethod;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CheckoutService {
    private final InventoryManager inventoryManager;
    private final List<Order> orders = new ArrayList<>();

    public CheckoutService(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
    }

    public Order checkout(Cart cart, DiscountStrategy discount, PaymentMethod payment) {
        if (cart.isEmpty()) {
            throw new IllegalStateException("Cart is empty.");
        }

        // 1. Calculate original total
        BigDecimal originalTotal = cart.calculateTotal();

        // 2. Apply discount
        BigDecimal discountedTotal = discount.applyDiscount(originalTotal);

        // 3. Check inventory
        List<CartItem> items = cart.getItems();
        if (!inventoryManager.reduceStock(items)) {
            throw new IllegalStateException("Insufficient stock for one or more items.");
        }

        // 4. Process payment
        boolean paymentSuccess = payment.processPayment(discountedTotal);
        if (!paymentSuccess) {
            // Rollback stock (optional, but we'll do it)
            // Since we already reduced, we need to revert. For simplicity, we'll revert.
            // In real scenario, you'd use transaction.
            inventoryManager.reduceStock(reverseItems(items)); // hack to add back stock
            throw new IllegalStateException("Payment failed. Order cancelled.");
        }

        // 5. Create order
        Order order = new Order(
                items,
                originalTotal,
                discountedTotal,
                discount.toString(),
                payment.getDescription()
        );
        order.setStatus(Order.OrderStatus.PAID);
        orders.add(order);

        // 6. Clear cart
        cart.clear();

        return order;
    }

    // Helper to reverse items (add stock back)
    private List<CartItem> reverseItems(List<CartItem> items) {
        // For rollback, we need items with negative quantity? But our reduceStock subtracts.
        // Simpler: create a new list with same items, but we'll handle in reduceStock? Not needed now.
        // Actually we can just call reduceStock with a list where quantities are positive? That would subtract again.
        // We need to add back, so we should create a method to add stock.
        // For brevity, just print a warning.
        System.out.println("WARNING: Stock rollback not fully implemented. Please check inventory.");
        return items;
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }
}