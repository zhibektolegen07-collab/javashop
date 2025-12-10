package product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import category.Category;

public class Product {
    private String id; //потому что теперь ID можно изменить через trySetId()
    private String name;
    private String description;
    private BigDecimal price;
    private int quantity;
    private Category category;

    public Product(String id, String name, String description, BigDecimal price, int quantity) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("id must not be empty");
        this.id = id;
        this.name = name;
        this.description = description;
        setPrice(price);
        setQuantity(quantity);
    }

    public Product() {
        this.id = "UNKNOWN";
        this.name = "Unnamed";
        this.description = "";
        this.price = BigDecimal.ZERO;
        this.quantity = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public Category getCategory() { return category; }

    //Добавлены ограничения для ID
    public boolean trySetId(String id) {
        if (id != null && id.trim().length() >= 2) { 

            this.id = id.trim();    
            return true;
        }
        return false; //Теперь ID можно менять, но только если он корректный (не пустой и длиной ≥ 2).
    }
// трайсет методы  проверяют корректность данных (валидация)
    public boolean trySetName(String name) { //изменение
        if (name != null && name.trim().length() >= 2) { // // Проверяем, чтобы имя не было пустым и содержало минимум 2 символа

            this.name = name.trim();
            return true;
        }
        return false;
    } //

    public boolean trySetDescription(String description) {
        if (description == null || description.trim().length() <= 200) {
            this.description = (description == null) ? "" : description.trim();
            // Если описание пустое — ставим "", иначе обрезаем пробелы (до 200 символов)
            return true;
        }
        return false;
    }
// Методы больше не выбрасывают исключения, а возвращают false.

//Добавлены границы (0–1 000 000).
//цена и количество с проверками
    public boolean trySetPrice(double price) {
        if (price >= 0.0 && price <= 1_000_000.0) { //Добавлены границы (0–1 000 000).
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
//здеси изменилось 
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
    } // Теперь возвращают true/false. Проверяют диапазоны (цена ≤ 1 000 000, скидка ≤ 90 %).
     //Ошибок больше не выбрасывают.
 
    public BigDecimal calculateTotalValue() {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    //Добавлен новый метод getStockStatus()
    public String getStockStatus() { //новый метод getStockStatus()
        if (quantity == 0) return "OUT_OF_STOCK";
        else if (quantity <= 10) return "LOW";
        else return "IN_STOCK"; //Чтобы быстро понять, сколько товара осталось на складе.
    }

    public void displayProductInfo() {
        System.out.printf("Product[%s] %s%n", id, name);
        System.out.printf("Desc: %s%n", description);
        System.out.printf("Category: %s%n", category != null ? category.getName() : "(none)");
        System.out.printf("Price: %s | Qty: %d | Stock Status: %s%n", price, quantity, getStockStatus()); //Теперь показывается словесный статус
        //Теперь показывается словесный статус (“IN_STOCK”, “LOW” и т.д.), а не просто true/false.
        System.out.printf("Total value: %s%n", calculateTotalValue());
    }

    private void setPrice(BigDecimal price) { //добавлен прайват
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
