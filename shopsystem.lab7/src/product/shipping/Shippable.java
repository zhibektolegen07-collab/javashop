package product.shipping; //Чтобы определить, что товар можно доставить.

import java.math.BigDecimal;

// NEW interface
public interface Shippable {
    BigDecimal shippingCostFor(int qty);
    //возвращает стоимость доставки в зависимости от количества товара
}
