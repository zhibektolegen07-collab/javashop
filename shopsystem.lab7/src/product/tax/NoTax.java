package product.tax; //налог не применяется

import java.math.BigDecimal;
import product.Product;

// NEW
public class NoTax implements TaxPolicy {
    @Override
    public BigDecimal applyTax(Product p, BigDecimal subtotal) { return subtotal; }
    @Override
    public String name() { return "NoTax"; }
}
