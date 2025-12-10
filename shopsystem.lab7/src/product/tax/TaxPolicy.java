package product.tax; //общий контракт для всех налоговых систем

import java.math.BigDecimal;
import product.Product;

// NEW interface
public interface TaxPolicy {
    ////принимает товар и сумму до налога, возвращает сумму с налогом
    BigDecimal applyTax(Product p, BigDecimal subtotal); 
    String name();
}
    