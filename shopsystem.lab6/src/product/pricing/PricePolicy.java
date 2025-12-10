package product.pricing;

import java.math.BigDecimal;
import product.Product;

public interface PricePolicy {
    String name();
    /** Рассчитать итоговую стоимость (BigDecimal) для qty единиц продукта (без доставки). */
    BigDecimal apply(Product p, int qty);
    default boolean applicableTo(Product p) { return true; }
}
