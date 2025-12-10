package product;

public class ShopDemo4 {
    public static void main(String[] args) {
        System.out.println("=== Physical Products ===");
        PhysicalProduct laptop = new PhysicalProduct("LP100", "Laptop", 450_000.0, 2.5);
        PhysicalProduct tv = new PhysicalProduct("TV200", "TV Samsung", "4K OLED", 750_000.0, 3, 12.0, 80.0, 10.0, 60.0);

        System.out.println(laptop);
        System.out.println(tv);
        System.out.println("Try set invalid dimensions: " + laptop.trySetDimensions(-1, 10, 10));

        System.out.println("\n=== Digital Products ===");
        DigitalProduct ebook = new DigitalProduct("EB100", "E-book", 1200.0, 500.0);
        DigitalProduct game = new DigitalProduct("GM200", "Cyberpunk", "Game Key", 29_990.0, 1, 45000.0, "XYZ-123-KEY");

        System.out.println(ebook);
        System.out.println(game);
        System.out.println("License key: " + ebook.getLicenceKey());
        System.out.println("ebook license required? " + ebook.isLicenseRequired());
        System.out.println("game license required? " + game.isLicenseRequired());
    }
}
