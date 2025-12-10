package product;

import java.math.BigDecimal;
import java.math.RoundingMode;

import product.shipping.ShippingPolicy;

public class PhysicalProduct extends Product {

    private double weightKg;
    private double lengthCm, widthCm, heightCm;

    // Новое: политика доставки
    private ShippingPolicy shippingPolicy;

    public PhysicalProduct(String id, String name, double price, double weightKg,
                           ShippingPolicy shippingPolicy) {
        super(id, name, price);
        trySetWeightKg(weightKg);
        this.shippingPolicy = shippingPolicy;
    }

    public PhysicalProduct(String id, String name, String description, double price, int quantity,
                           double weightKg, double l, double w, double h,
                           ShippingPolicy shippingPolicy) {
        super(id, name, description, price, quantity);
        trySetWeightKg(weightKg);
        trySetDimensions(l, w, h);
        this.shippingPolicy = shippingPolicy;
    }

    // ==============================
    //  Методы валидации
    // ==============================

    public boolean trySetWeightKg(double v) {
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

    // ==============================
    //  Новая логика доставки — делегирование
    // ==============================

    public BigDecimal shippingCostFor(int qty) {
        return shippingPolicy.calculateShipping(this, qty);
    }

    // ==============================
    //  Расчет итоговой цены
    // ==============================

    @Override
    public BigDecimal finalPrice(int qty, product.pricing.PricePolicy policy) {
        BigDecimal base = super.finalPrice(qty, policy);
        return base.add(shippingCostFor(qty)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal finalPrice(int qty, java.util.List<product.pricing.PricePolicy> policies) {
        BigDecimal base = super.finalPrice(qty, policies);
        return base.add(shippingCostFor(qty)).setScale(2, RoundingMode.HALF_UP);
    }

    // ==============================
    //  Геттеры (нужны для ShippingPolicy)
    // ==============================

    public double getWeightKg() {
        return weightKg;
    }

    public double getLengthCm() {
        return lengthCm;
    }

    public double getWidthCm() {
        return widthCm;
    }

    public double getHeightCm() {
        return heightCm;
    }

    @Override
    public String toString() {
        return String.format("""
                %s
                Weight: %.2f kg
                Size: %.1f x %.1f x %.1f cm
                ========================
                """,
                super.toString(), weightKg, lengthCm, widthCm, heightCm);
    }
}
