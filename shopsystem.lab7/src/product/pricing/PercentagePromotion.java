package product.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

// NEW
public class PercentagePromotion extends Promotion {
    private final BigDecimal percent;

    public PercentagePromotion(double percent) {
        this.percent = BigDecimal.valueOf(Math.max(0.0, Math.min(100.0, percent)));
    }

    @Override
public String name() {
    return "PercentagePromotion-10%";
}


@Override
protected BigDecimal applyDiscount(BigDecimal base, Product p, int qty) {
    BigDecimal discount = base.multiply(percent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    return base.subtract(discount);
}

}
//точно рассчитывает новую цену и возвращает уменьшенную сумму