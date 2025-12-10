    package product.pricing;

    import java.math.BigDecimal;
    import product.Product;

    // NEW abstract class (Template Method алгортим)
    public abstract class Promotion implements PricePolicy {

        @Override
        public final BigDecimal apply(Product p, int qty) {
            if (p == null || qty <= 0) return BigDecimal.ZERO; 
            BigDecimal base = p.getPrice().multiply(BigDecimal.valueOf(qty));
            return applyDiscount(base, p, qty).setScale(2, java.math.RoundingMode.HALF_UP);
        }

        //  наследник реализует свой способ расчёта скидки
        protected abstract BigDecimal applyDiscount(BigDecimal base, Product p, int qty);
    }
