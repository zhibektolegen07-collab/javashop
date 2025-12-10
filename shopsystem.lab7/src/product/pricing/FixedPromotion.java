package product.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

public class FixedPromotion extends Promotion {

    private final BigDecimal fixedAmount;

    public FixedPromotion(double fixedAmount) {
        this.fixedAmount = BigDecimal.valueOf(fixedAmount);
    }

    @Override
    protected BigDecimal applyDiscount(BigDecimal base, Product p, int qty) {
        // скидка = базовая цена минус фиксированная сумма
        BigDecimal discounted = base.subtract(fixedAmount);
        // Если скидка больше базовой цены, цена не может быть отрицательной
        if (discounted.compareTo(BigDecimal.ZERO) < 0) {
            discounted = BigDecimal.ZERO;
        }
        return discounted.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String name() {
        return "PromoFixed-" + fixedAmount;
    }
}
