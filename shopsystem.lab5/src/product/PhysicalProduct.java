package product;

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
