package category;  

import java.util.ArrayList; //чтобы хранить товары 
import java.util.Collections; //чтобы защитить внутренний список от внешних изменений
import java.util.List;
import java.math.BigDecimal;
import product.Product;

public class Category {
    private final String id;                     // Уникальный идентификатор категории 
    private String name;                         // Название категории
    private String description;                  // Описание категории
    private final List<Product> products = new ArrayList<>(); //создает Список товаров; сам список нельзя заменит,можно добавлять/удалять элементы
//Конструктор класса Category
    public Category(String id, String name, String description) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be empty");
        }
        this.id = id; 
        this.name = name;
        this.description = description; 
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; } //setName позволяет обновить имя категории
    public String getDescription() { return description; } 
    public void setDescription(String description) { this.description = description; }//Устанавливает/изменяет описание категории 

    public List<Product> getProducts() { 
        return Collections.unmodifiableList(products); // Возвращаем неизменяемый список
    }

    public void addProduct(Product p) {  
        if (p == null) throw new IllegalArgumentException("product is null"); 
        if (!products.contains(p)) { // Если товар не содержится в списке товаров, то добавляем его.
            products.add(p); 
            p.setCategory(this); //устанавливает товару ссылку на эту категорию.
        }
    }

    public void removeProduct(Product p) { 
        if (p == null) return; 
        if (products.remove(p) && p.getCategory() == this) { 
            p.setCategory(null);
        } // Если товар удален из списка товаров то отвязывает от этой категории,
        //чтобы больше не считался её частью.
    }
 
    public BigDecimal getTotalValue() { 
        BigDecimal total = BigDecimal.ZERO; //Создай переменную total, и пока она равна нулю    
        for (Product p : products) { 
            total = total.add(p.calculateTotalValue()); 
        }
        return total;
    }

    public void displayCategoryInfo() {
        System.out.println("=== Category ===");
        System.out.printf("ID: %s | Name: %s%n", id, name);
        System.out.printf("Description: %s%n", description);
        System.out.printf("Products: %d%n", products.size());  
        for (Product p : products) {  //Выводим информацию о каждом продукте
            p.displayProductInfo(); 
            System.out.println();
        }
        System.out.printf("Total category value: %s%n", getTotalValue()); 
        System.out.println("===============");
    }
}
