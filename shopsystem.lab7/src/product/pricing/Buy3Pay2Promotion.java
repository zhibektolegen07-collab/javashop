package product.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

public class Buy3Pay2Promotion extends Promotion {

    @Override
    protected BigDecimal applyDiscount(BigDecimal base, Product p, int qty) {
        int free = qty / 3;
        BigDecimal discount = p.getPrice().multiply(BigDecimal.valueOf(free));
        return base.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String name() {
        return "Buy 3 Pay 2";
    }
}
