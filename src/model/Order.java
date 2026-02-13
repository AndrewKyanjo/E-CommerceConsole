package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String orderId;
    private final List<CartItem> items;
    private final BigDecimal originalTotal;
    private final BigDecimal discountedTotal;
    private final String discountDescription;
    private final String paymentMethod;
    private final LocalDateTime orderDate;
    private OrderStatus status;

    public enum OrderStatus { PENDING, PAID, SHIPPED, CANCELLED }

    public Order(List<CartItem> items, BigDecimal originalTotal, BigDecimal discountedTotal,
                 String discountDescription, String paymentMethod) {
        this.orderId = UUID.randomUUID().toString().substring(0, 8);
        this.items = List.copyOf(items);
        this.originalTotal = originalTotal;
        this.discountedTotal = discountedTotal;
        this.discountDescription = discountDescription;
        this.paymentMethod = paymentMethod;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }

    // Getters
    public String getOrderId() { return orderId; }
    public List<CartItem> getItems() { return items; }
    public BigDecimal getOriginalTotal() { return originalTotal; }
    public BigDecimal getDiscountedTotal() { return discountedTotal; }
    public String getDiscountDescription() { return discountDescription; }
    public String getPaymentMethod() { return paymentMethod; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Order #%s | Date: %s | Total: $%.2f (was $%.2f) | Payment: %s | Status: %s",
                orderId, orderDate.toLocalDate(), discountedTotal, originalTotal, paymentMethod, status);
    }
}