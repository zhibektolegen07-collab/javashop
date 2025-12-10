package product;

import category.Category;

public class ShopDemo {
    public static void main(String[] args) {
        Category electronics = new Category("C1", "Electronics", "Devices and gadgets");

        Product p1 = new Product();  // no-args
        Product p2 = new Product("P100", "Notebook", 950.0);  // required
        Product p3 = new Product("P200", "Headphones", "BT 5.0", 14990.0, 5, electronics);  // full
        Product p4 = Product.of("P300", "Pencil", 120.0);  // static factory
        Product p5 = Product.freeSample("Sticker");  // static factory

        System.out.println();
        System.out.println("=== Created Products ===");
        p1.displayProductInfo();
        System.out.println();
        p2.displayProductInfo();
        System.out.println();
        p3.displayProductInfo();
        System.out.println();
        p4.displayProductInfo();
        System.out.println();
        p5.displayProductInfo();

        System.out.println();
        System.out.println("=== Applying Discount for notebook ===");
        System.out.println("Before discount: " + p2.getPrice());
        p2.applyDiscount(50);
        System.out.println("After 50% discount: " + p2.getPrice());
        System.out.println("=== Applying Discount for headfone ===");
        System.out.println("Before discount: " + p3.getPrice());
        p3.applyDiscount(50);
        System.out.println("After 50% discount: " + p3.getPrice());
        System.out.println("=== Applying Discount for pencil ===");
        System.out.println("Before discount: " + p4.getPrice());
        p4.applyDiscount(50);
        System.out.println("After 50% discount: " + p4.getPrice());
        System.out.println("Created count = " + Product.getCreatedCount());
    }
}
