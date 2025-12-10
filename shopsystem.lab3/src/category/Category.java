package category;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.math.BigDecimal;
import product.Product;

public class Category {
    private final String id;
    private String name;
    private String description;
    private final List<Product> products = new ArrayList<>();

    public Category(String id, String name, String description) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("id must not be empty");
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }
//здесь изменилось
    public boolean addProduct(Product p) { //addProduct возвращает boolean
        if (p == null || products.contains(p)) return false; //Нет throw — теперь return false
        products.add(p);
        p.trySetCategory(this); //trySet
        return true;
    }

    public void removeProduct(Product p) {
        if (p == null) return;
        //здесь с сет изменилось на трайсет 
        if (products.remove(p) && p.getCategory() == this)
            p.trySetCategory(null); //tryset выполняет проверку перед изменением
    }

    public BigDecimal getTotalValue() {
        BigDecimal total = BigDecimal.ZERO;
        for (Product p : products)
            total = total.add(p.calculateTotalValue());
        return total;
    }

    public void displayCategoryInfo() {
        System.out.println("=== Category ===");
        System.out.printf("ID: %s | Name: %s%n", id, name);
        System.out.printf("Description: %s%n", description);
        System.out.printf("Products: %d%n", products.size());
        for (Product p : products) {
            p.displayProductInfo();
            System.out.println();
        }
        System.out.printf("Total category value: %s%n", getTotalValue());
        System.out.println("===============");
    }
}
