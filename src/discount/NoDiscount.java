package discount;

import service.DiscountStrategy;
import java.math.BigDecimal;

public class NoDiscount implements DiscountStrategy {
    @Override
    public BigDecimal applyDiscount(BigDecimal total) {
        return total;
    }

    @Override
    public String toString() {
        return "No discount";
    }
}