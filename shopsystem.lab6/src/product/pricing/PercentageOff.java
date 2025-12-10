package product.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

public class PercentageOff implements PricePolicy {
    private final BigDecimal percent; // 0..100

    public PercentageOff(double percent) {
        double p = Math.max(0.0, Math.min(100.0, percent));
        this.percent = BigDecimal.valueOf(p);
    }

    @Override public String name() { return "Percent-" + percent + "%"; }

    @Override
    public BigDecimal apply(Product p, int qty) {
        if (qty <= 0) return BigDecimal.ZERO;
        BigDecimal hundred = BigDecimal.valueOf(100);
        BigDecimal multiplier = BigDecimal.ONE.subtract(percent.divide(hundred, 6, RoundingMode.HALF_UP));
        BigDecimal unit = p.getPrice().multiply(multiplier);
        return unit.setScale(2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(qty));
    }
}
