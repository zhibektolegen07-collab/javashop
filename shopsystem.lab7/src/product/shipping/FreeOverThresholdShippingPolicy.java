package product.shipping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.PhysicalProduct;

public class FreeOverThresholdShippingPolicy implements ShippingPolicy {

    private final double threshold;

    public FreeOverThresholdShippingPolicy(double threshold) {
        this.threshold = threshold;
    }

    @Override
public BigDecimal calculateShipping(PhysicalProduct p, int qty) {
    BigDecimal total = p.getPrice().multiply(BigDecimal.valueOf(qty));
    if (total.compareTo(BigDecimal.valueOf(threshold)) >= 0) {
        return BigDecimal.ZERO;
    }
    BigDecimal cost = BigDecimal.valueOf(p.getWeightKg()).multiply(BigDecimal.valueOf(100));
    return cost.setScale(2, RoundingMode.HALF_UP);
}

}
