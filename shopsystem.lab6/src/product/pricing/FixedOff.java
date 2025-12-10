package product.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

public class FixedOff implements PricePolicy {
    private final BigDecimal off;

    public FixedOff(double off) {
        this.off = BigDecimal.valueOf(Math.max(0.0, off));
    }

    @Override public String name() { return "Fixed-" + off; }

    @Override
    public BigDecimal apply(Product p, int qty) {
        if (qty <= 0) return BigDecimal.ZERO;
        BigDecimal unit = p.getPrice().subtract(off);
        if (unit.compareTo(BigDecimal.ZERO) < 0) unit = BigDecimal.ZERO;
        return unit.setScale(2, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(qty));
    }
}
