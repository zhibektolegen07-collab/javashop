package product;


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
