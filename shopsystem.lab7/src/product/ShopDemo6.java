package product;

import product.pricing.*;
import product.tax.*;
import product.shipping.*;

import java.util.*;
import java.math.BigDecimal;

public class ShopDemo6 {
    public static void main(String[] args) {

        // НОВОЕ: назначаем политику доставки
        ShippingPolicy policy = new FreeOverThresholdShippingPolicy(200000); // бесплатная после 200k

        PhysicalProduct laptop = new PhysicalProduct(
                "LP100",
                "Laptop",
                450000.0,
                2.0,
                policy
        );

        laptop.trySetDimensions(35, 24, 2);

        DigitalProduct ebook = new DigitalProduct("EB100", "E-book", 1200.0, 500.0);

        List<Product> items = List.of(laptop, ebook);

        // Промо включая новую Buy3Pay2
        List<Promotion> promotions = List.of(
                new PercentagePromotion(10.0),
                new FixedPromotion(50.0),
                new BogoHalfPromotion(),
                new Buy3Pay2Promotion()      // НОВАЯ АКЦИЯ
        );

        // Налоги
        List<TaxPolicy> taxes = List.of(
                new NoTax(),
                new FlatVat(12.0),
                new ReducedDigitalVat(5.0),
                new ProgressiveVat()         // НОВЫЙ НАЛОГ
        );

        for (Product p : items) {
            for (int qty : new int[]{1, 2, 3, 4, 5, 6}) {

                System.out.println("\n--- " + p.getName() + " qty=" + qty);

                BigDecimal bestPromo = null;
                Promotion bestPolicy = null;

                for (Promotion promo : promotions) {
                    BigDecimal val = promo.apply(p, qty);
                    if (bestPromo == null || val.compareTo(bestPromo) < 0) {
                        bestPromo = val;
                        bestPolicy = promo;
                    }
                    System.out.printf("%s: %s%n", promo.name(), val);
                }

                System.out.printf("Best promotion: %s -> %s%n",
                        bestPolicy != null ? bestPolicy.name() : "none", bestPromo);

                for (TaxPolicy tax : taxes) {

                    BigDecimal taxed = tax.applyTax(p, bestPromo);
                    System.out.printf("With %s: %s%n", tax.name(), taxed);

                    BigDecimal shipping = BigDecimal.ZERO;
                    if (p instanceof PhysicalProduct phys) {
                        shipping = phys.shippingCostFor(qty);
                        System.out.printf("Shipping cost: %s%n", shipping);
                    } else {
                        System.out.println("Shipping cost: none (digital)");
                    }

                    BigDecimal finalTotal = taxed.add(shipping);
                    System.out.printf("Final price (with %s and shipping): %s%n",
                            tax.name(), finalTotal);
                }
            }
        }
    }
}
