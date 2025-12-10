package product;


import java.math.BigDecimal;

public class DigitalProduct extends Product {
    private double downloadSizeMb;
    private String licenseKey;

    public DigitalProduct() {
        super();
        this.downloadSizeMb = 0;
        this.licenseKey = null;
    }

    public DigitalProduct(String id, String name, double price, double downloadSizeMb) {
        super(id, name, price);
        trySetDownloadSizeMb(downloadSizeMb);
    }

    public DigitalProduct(String id, String name, String description,
                          double price, int quantity,
                          double downloadSizeMb, String licenseKey) {
        super(id, name, description, price, quantity);
        trySetDownloadSizeMb(downloadSizeMb);
        trySetLicenseKey(licenseKey);

    }

    public boolean trySetDownloadSizeMb(double v) { //метод проверяет, можно ли задать размер файла
        if (v >= 0 && v <= 1_000_000) {
            this.downloadSizeMb = v;
            return true;
        }
        return false;
    }

    public boolean trySetLicenseKey(String key) { //метод задает лицензионный ключ
        if (key == null || key.length() <= 64) {
            this.licenseKey = key;
            return true;
        }
        return false;
    }

    public boolean isLicenseRequired() { //проверяет, нужна ли лицензия для этого товара
        return licenseKey != null && !licenseKey.isBlank();
    }
    public String getLicenceKey(){
        return licenseKey;
    }

    // -------------------------
    // Игнорируем BogoHalf для цифровых товаров.
    // -------------------------
    @Override
    public BigDecimal finalPrice(int qty, product.pricing.PricePolicy policy) {
        if (policy == null) return super.finalPrice(qty);
        if (policy instanceof product.pricing.BogoHalfPromotion) {
            // BOGO не применяется к цифровым — вернём базовую цену
            return super.finalPrice(qty);
        }
        return super.finalPrice(qty, policy);
    }

    @Override
    public BigDecimal finalPrice(int qty, java.util.List<product.pricing.PricePolicy> policies) {
        if (policies == null || policies.isEmpty()) return super.finalPrice(qty);
        java.util.List<product.pricing.PricePolicy> filtered = new java.util.ArrayList<>();
        for (product.pricing.PricePolicy p : policies) {
            if (!(p instanceof product.pricing.BogoHalfPromotion)) filtered.add(p);
        }
        if (filtered.isEmpty()) return super.finalPrice(qty);
        return super.finalPrice(qty, filtered);
    }

    @Override
    public String toString() {
        return String.format("""
                %s
                Download size: %.2f MB
                License required: %s
                ======================
                """,
                super.toString(),
                downloadSizeMb,
                isLicenseRequired());
    }
}
 
    

