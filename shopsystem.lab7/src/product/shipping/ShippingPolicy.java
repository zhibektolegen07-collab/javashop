package product.shipping;

import java.math.BigDecimal;
import product.PhysicalProduct;

public interface ShippingPolicy {
    BigDecimal calculateShipping(PhysicalProduct product, int qty);
}
