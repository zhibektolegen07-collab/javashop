package product; // Объявляем пакет для класса Product

import java.math.BigDecimal;
import java.math.RoundingMode;      
import category.Category;

public class Product {
    private final String id;            
    private String name;                
    private String description;         
    private BigDecimal price;           
    private int quantity;               
    private Category category;          //Ссылка на категорию (может быть null)

    public Product(String id, String name, String description, BigDecimal price, int quantity) { 
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be empty");
        }
        this.id = id;
        this.name = name;
        this.description = description;
        setPrice(price);   //метод  для установки и проверки цены
        setQuantity(quantity); 
    }

    public Product() {  
        this.id = "UNKNOWN";
        this.name = "Unnamed";
        this.description = "";
        this.price = BigDecimal.ZERO;
        this.quantity = 0;
    } // Он нужен для того, чтобы можно было создать объект Product, не указывая никаких данных.

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }  
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }

    public void setPrice(BigDecimal price) {   //цена товара
        if (price == null) throw new IllegalArgumentException("price must not be null"); 
        if (price.signum() < 0) throw new IllegalArgumentException("price must be >= 0");  
        this.price = price.setScale(2, RoundingMode.HALF_UP);
    }

    public int getQuantity() { return quantity; } 

    private void setQuantity(int quantity) { 
        if (quantity < 0) throw new IllegalArgumentException("quantity must be >= 0"); 
        this.quantity = quantity;                                                                                                                                       
    }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; } 
    public boolean isInStock() { return quantity > 0; } 

    public void addStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount must be > 0"); 
        this.quantity += amount; //Увеличивает количество на указанное число.
    }

    public void sellProduct(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("amount must be > 0");
        if (amount > this.quantity) throw new IllegalArgumentException("not enough stock"); //Проверяет, хватает ли товара на складе.
        this.quantity -= amount; //Уменьшает количество товара на складе
    }

    public void applyDiscount(double percent) {  
        if (percent < 0 || percent > 100) 
            throw new IllegalArgumentException("percent must be between 0 and 100"); 
        BigDecimal multiplier = BigDecimal.valueOf(1 - percent / 100.0); //Уменьшает цену на указанный процент.
        this.price = this.price.multiply(multiplier).setScale(2, RoundingMode.HALF_UP);         
    }

    public BigDecimal calculateTotalValue() {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    } //Умножает цену на количество и возвращает результат с

    public void displayProductInfo() {
        System.out.printf("Product[%s] %s%n", id, name);
        System.out.printf("Desc: %s%n", description);
        System.out.printf("Category: %s%n", category != null ? category.getName() : "(none)");
        System.out.printf("Price: %s | Qty: %d | In stock: %b%n", price, quantity, isInStock());
        System.out.printf("Total value: %s%n", calculateTotalValue());
    }
}
