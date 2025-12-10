package product.shipping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.PhysicalProduct;

public class SimpleWeightShippingPolicy implements ShippingPolicy {

    @Override
    public BigDecimal calculateShipping(PhysicalProduct p, int qty) {
        double cost = p.getWeightKg() * 100;
        return BigDecimal.valueOf(cost).setScale(2, RoundingMode.HALF_UP);
    }
}
