package product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import category.Category;

public class Product {
    private String id;
    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
    private Category category;

    //  добавлены статические поля и методы
    public static final String DEFAULT_CURRENCY = "KZT"; // просто метка валюты
    private static int SEQ = 1;           // внутренний счётчик, помогает автоматически присваивать id
    private static int createdCount = 0;  // считает сколько продуктов создано

//Методы для статических полей.         каждый раз, когда ты создаёшь продукт, вызывается этот метод.
    private static String nextSeq() { 
        return String.valueOf(SEQ++); //он возвращает текущее значение счетчика, а потом увеличивает его на 1
    }

    public static int getCreatedCount() {
        return createdCount; //возвращает, сколько объектов вообще создано
    }
    //   добавлены 3 конструктора

    // 1. Конструктор без аргументов — безопасные дефолты
    public Product() {
        this.id = "AUTO-" + nextSeq();
        this.name = "Unnamed";
        this.description = null;
        this.price = BigDecimal.ZERO;
        this.quantity = 0;
        this.category = null;
        createdCount++;
    } //айди создается автоматический а счетчик увеличивается       

    // обязательными аргументами
    public Product(String id, String name, double price) { //чобы у каждого товара был свой айди и т.д.
        this(); // вызывает no-args
        trySetId(id);
        trySetName(name);
        trySetPrice(price);
        
    } //Он использует guard-методы

    // с полным набором аргументов
    public Product(String id, String name, String description, double price, int quantity, Category category) {
        this(id, name, price);
        trySetDescription(description);
        trySetQuantity(quantity);   //потом заполняет остальные поля
        trySetCategory(category);
         //каждый конструктор увеличивает createdCount
    }
    
    //   добавлены 2 статические фабрики

    
    public static Product of(String id, String name, double price) {   
        return new Product(id, name, price);
    } // метод делает то же самое но проще и с возможностью менять логику создания

    //Готовит бесплатный образец
    public static Product freeSample(String name) { //создает “бесплатный образец”  готовый объект со значениями
        Product p = new Product();
        p.trySetName(name);
        p.trySetPrice(0.0);
        p.trySetQuantity(1);
        return p;
    }

    

    public Product(String id, String name, String description, BigDecimal price, int quantity) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("id must not be empty");
        this.id = id;
        this.name = name;
        this.description = description;
        setPrice(price);
        setQuantity(quantity);
        createdCount++;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public Category getCategory() { return category; }

    public boolean trySetId(String id) {
        if (id != null && id.trim().length() >= 2) {
            this.id = id.trim();
            return true;
        }
        return false;
    }

    public boolean trySetName(String name) {
        if (name != null && name.trim().length() >= 2) {
            this.name = name.trim();
            return true;
        }
        return false;
    }

    public boolean trySetDescription(String description) {
        if (description == null || description.trim().length() <= 200) {
            this.description = (description == null) ? "" : description.trim();
            return true;
        }
        return false;
    }

    public boolean trySetPrice(double price) {
        if (price >= 0.0 && price <= 1_000_000.0) {
            this.price = BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP);
            return true;
        }
        return false;
    }

    public boolean trySetQuantity(int quantity) {
        if (quantity >= 0 && quantity <= 1_000_000) {
            this.quantity = quantity;
            return true;
        }
        return false;
    }

    public boolean trySetCategory(Category category) {
        if (category != null) {
            this.category = category;
            return true;
        }
        return false;
    }

    public boolean addStock(int amount) {
        if (amount > 0 && this.quantity + amount <= 1_000_000) {
            this.quantity += amount;
            return true;
        }
        return false;
    }

    public boolean sellProduct(int amount) {
        if (amount > 0 && amount <= this.quantity) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }

    public boolean applyDiscount(double percent) {
        if (percent >= 0 && percent <= 90) {
            BigDecimal multiplier = BigDecimal.valueOf(1 - percent / 100.0);
            this.price = this.price.multiply(multiplier).setScale(2, RoundingMode.HALF_UP);
            return true;
        }
        return false;
    }

    public BigDecimal calculateTotalValue() {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    public String getStockStatus() {
        if (quantity == 0) return "OUT_OF_STOCK";
        else if (quantity <= 10) return "LOW";
        else return "IN_STOCK";
    }

    public void displayProductInfo() {
        System.out.printf("Product[%s] %s%n", id, name);
        System.out.printf("Desc: %s%n", description);
        System.out.printf("Category: %s%n", category != null ? category.getName() : "(none)");
        System.out.printf("Price: %s | Qty: %d | Stock Status: %s%n", price, quantity, getStockStatus());
        System.out.printf("Total value: %s%n", calculateTotalValue());
    }

    private void setPrice(BigDecimal price) {
        if (price == null)
            throw new IllegalArgumentException("price must not be null");
        if (price.signum() < 0)
            throw new IllegalArgumentException("price must be >= 0");
        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }

    private void setQuantity(int quantity) {
        if (quantity < 0)
            throw new IllegalArgumentException("quantity must be >= 0");
        this.quantity = quantity;
    }
}
