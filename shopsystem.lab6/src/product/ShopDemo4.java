package product;

import product.pricing.*;
import java.util.List;
import java.math.BigDecimal;

public class ShopDemo4 {
    public static void main(String[] args) {
        PhysicalProduct laptop = new PhysicalProduct("LP100", "Laptop", 450000.0, 2.5);
        laptop.trySetDimensions(35, 24, 2);

        DigitalProduct ebook = new DigitalProduct("EB100", "E-book", 1200.0, 500.0);

        List<Product> items = List.of(laptop, ebook);
        List<PricePolicy> policies = List.of(
                new PercentageOff(10.0),
                new FixedOff(50.0),
                new BogoHalf()
        );

        for (Product p : items) {
            for (int qty : new int[]{1, 2, 3}) {
                System.out.println("\n--- " + p.getName() + " qty=" + qty);
                System.out.printf("Base: %s%n", p.finalPrice(qty));
                for (PricePolicy pol : policies) {
                    System.out.printf("%s ? %s%n", pol.name(), p.finalPrice(qty, pol));
                }
                System.out.printf("Best deal: %s%n", p.finalPrice(qty, policies));

                
                BigDecimal shipping = BigDecimal.ZERO.setScale(2);
                if (p instanceof PhysicalProduct) {
                    shipping = ((PhysicalProduct) p).shippingCostFor(qty);
                }
                System.out.printf("Shipping cost applied: %s%n", shipping);
            }
        }
    }
}
