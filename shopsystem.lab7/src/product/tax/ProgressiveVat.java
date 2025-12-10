package product.tax;

import java.math.BigDecimal;
import java.math.RoundingMode;
import product.Product;

public class ProgressiveVat implements TaxPolicy {

    @Override
    public BigDecimal applyTax(Product p, BigDecimal price) {

        double v = price.doubleValue();

        double percent;
        if (v < 100) percent = 5; //здесь у нас говорится о том, что если цена товара меньше 100 тенге, то налог составляет 5%
        else if (v <= 500) percent = 10; //здесь у нас говорится о том, что если цена товара больше 100, но меньше или равно 500, то налог составляет 10%
        else percent = 15; //здесь у нас говорится о том, что если цена товара больше 500, то налог составляет 15%

        double taxed = v * (1 + percent / 100);
        return BigDecimal.valueOf(taxed).setScale(2, RoundingMode.HALF_UP);
    } //это показывает модель прогрессивного налога 

    @Override
    public String name() {
        return "Progressive VAT";
    }
}
