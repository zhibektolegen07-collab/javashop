package product.tax; //Для расчёта общего налога НДС (то есть, 12% для всех товаров)

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

// NEW
public class FlatVat implements TaxPolicy {
    private final BigDecimal percent;

    public FlatVat(double percent) {
        this.percent = BigDecimal.valueOf(percent);
    }

    @Override
    public BigDecimal applyTax(Product p, BigDecimal subtotal) {
        BigDecimal tax = subtotal.multiply(percent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        return subtotal.add(tax);
    }

    @Override
    public String name() { return "FlatVAT-" + percent + "%"; }
}
