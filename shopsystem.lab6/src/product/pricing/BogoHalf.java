package product.pricing;

import java.math.BigDecimal;
import product.Product;

public class BogoHalf implements PricePolicy {
    @Override public String name() { return "BOGO-HALF"; }

    @Override
    public BigDecimal apply(Product p, int qty) {
        if (qty <= 0) return BigDecimal.ZERO;
        int pairs = qty / 2;
        int singles = qty % 2;
        BigDecimal price = p.getPrice();
        BigDecimal pairCost = price.multiply(BigDecimal.valueOf(1.5)).multiply(BigDecimal.valueOf(pairs));
        BigDecimal singleCost = price.multiply(BigDecimal.valueOf(singles));
        return pairCost.add(singleCost).setScale(2, java.math.RoundingMode.HALF_UP);
    }

    // альтернативно можно сделать applicableTo чтобы автоматически исключать цифровые продукты,
    // но в текущем решении DigitalProduct фильтрует BogoHalf сам.
}
