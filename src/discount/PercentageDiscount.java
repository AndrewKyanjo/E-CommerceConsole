package discount;

import service.DiscountStrategy;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PercentageDiscount implements DiscountStrategy {
    private final BigDecimal percentage; // e.g., 0.10 for 10%

    public PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 1) {
            throw new IllegalArgumentException("Percentage must be between 0 and 1");
        }
        this.percentage = BigDecimal.valueOf(percentage);
    }

    @Override
    public BigDecimal applyDiscount(BigDecimal total) {
        BigDecimal discount = total.multiply(percentage).setScale(2, RoundingMode.HALF_UP);
        return total.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return percentage.multiply(BigDecimal.valueOf(100)) + "% off";
    }
}