package service;

import java.math.BigDecimal;

@FunctionalInterface
public interface DiscountStrategy {
    BigDecimal applyDiscount(BigDecimal total);
}