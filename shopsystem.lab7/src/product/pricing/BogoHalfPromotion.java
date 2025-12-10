package product.pricing;

import java.math.BigDecimal;
import product.Product;

// NEW
public class BogoHalfPromotion extends Promotion {
    @Override
    public String name() { return "Promo-BOGOHalf"; }

    @Override
    protected BigDecimal applyDiscount(BigDecimal base, Product p, int qty) {
        int pairs = qty / 2; //Делит количество на пары и остатки.
        int singles = qty % 2; //Остаток добавляется по полной стоимости
        BigDecimal price = p.getPrice();
        //Каждая пара считается как 1,5 товара по цене
        BigDecimal cost = price.multiply(BigDecimal.valueOf(pairs * 1.5 + singles)); 
        return cost;
    }
}
//Класс считает, сколько таких “пар” у тебя в корзине, и уменьшает итоговую цену