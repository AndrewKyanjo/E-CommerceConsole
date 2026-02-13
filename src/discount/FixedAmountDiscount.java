package discount;

import service.DiscountStrategy;
import java.math.BigDecimal;

public class FixedAmountDiscount implements DiscountStrategy {
    private final BigDecimal amount;

    public FixedAmountDiscount(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Discount amount cannot be negative");
        this.amount = BigDecimal.valueOf(amount);
    }

    @Override
    public BigDecimal applyDiscount(BigDecimal total) {
        return total.subtract(amount).max(BigDecimal.ZERO).setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    @Override
    public String toString() {
        return "$" + amount + " off";
    }
}