package product;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class PhysicalProduct extends Product {
    private double weightKg;
    private double lengthCm, widthCm, heightCm;

    public PhysicalProduct() {
        super();
    }

    public PhysicalProduct(String id, String name, double price, double weightKg) {
        super(id, name, price);
        trySetWeightKg(weightKg); //задает вес
    }

    public PhysicalProduct(String id, String name, String description, double price, int quantity,
                           double weightKg, double l, double w, double h) {
        super(id, name, description, price, quantity);
        trySetWeightKg(weightKg);
        trySetDimensions(l, w, h);

    }

    public boolean trySetWeightKg(double v) { //метод чтобы безопасно задать вес
        if (v >= 0 && v <= 1000) {
            weightKg = v;
            return true;
        }
        return false;
    }

    public boolean trySetDimensions(double l, double w, double h) {
        if (l >= 0 && l <= 1000 && w >= 0 && w <= 1000 && h >= 0 && h <= 1000) {
            lengthCm = l;
            widthCm = w;
            heightCm = h;
            return true;
        }
        return false;
    }

    public double estimateShippingCost() {
        double volumetric = (lengthCm * widthCm * heightCm) / 5000.0;
        double billable = Math.max(weightKg, volumetric);
        return billable * 100.0; // тенге
    }

    // BigDecimal-обёртка для стоимости доставки
    public BigDecimal estimateShippingCostBig() {
        double cost = estimateShippingCost();
        return BigDecimal.valueOf(cost).setScale(2, RoundingMode.HALF_UP);
    }

    
    private boolean isFreeShipping(int qty) {
        double totalWeight = this.weightKg * qty;
        return totalWeight > 2.0;
    }

    
    public BigDecimal shippingCostFor(int qty) {
        if (isFreeShipping(qty)) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);   
        }
        return estimateShippingCostBig();
    }


    @Override
    public java.math.BigDecimal finalPrice(int qty, product.pricing.PricePolicy policy) {
        BigDecimal productsCost = super.finalPrice(qty, policy);
        return productsCost
                .add(shippingCostFor(qty))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public java.math.BigDecimal finalPrice(int qty, java.util.List<product.pricing.PricePolicy> policies) {
        BigDecimal productsCost = super.finalPrice(qty, policies);
        return productsCost
                .add(shippingCostFor(qty))
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return String.format("""                

                %s
                Weight: %.2f kg
                Size: %.1f x %.1f x %.1f cm
                Shipping cost: %.2f KZT
                ========================
                """,
                super.toString(),
                weightKg, lengthCm, widthCm, heightCm, estimateShippingCost());
    }
}