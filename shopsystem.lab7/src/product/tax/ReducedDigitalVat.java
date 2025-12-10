package product.tax; //Чтобы применять пониженный налог только к цифровым товарам (например, 5%)

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;
import product.DigitalProduct;

// NEW
public class ReducedDigitalVat implements TaxPolicy {
    private final BigDecimal percent;

    public ReducedDigitalVat(double percent) {
        this.percent = BigDecimal.valueOf(percent);
    }

    @Override
    public BigDecimal applyTax(Product p, BigDecimal subtotal) {
        if (p instanceof DigitalProduct) {
            BigDecimal tax = subtotal.multiply(percent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            return subtotal.add(tax);
        }
        return subtotal; // нет налога для физических
    }

    @Override
    public String name() { return "ReducedDigitalVAT-" + percent + "%"; }
}
