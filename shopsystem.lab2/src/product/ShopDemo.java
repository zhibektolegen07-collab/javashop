package product;                                  // Пакет демо-класса (он использует Product и Category)

import java.math.BigDecimal;                      // Импортируем BigDecimal для цен
import category.Category;                         // Импортируем Category (находится в другом пакете)

public class ShopDemo {                           // Класс с методом main — точка входа
    public static void main(String[] args) {      // Метод main запускает демонстрацию
        Category phones = new Category(           // Создаем категорию "Phones"
                "c1", "Phones", "Smartphones and accessories");
        Category laptops = new Category(          // Создаем категорию "Laptops"
                "c2", "Laptops", "Portable computers");

        Product iphone = new Product(             // Создаем товар iPhone
                "p1", "iPhone 15", "128GB", new BigDecimal("399999.99"), 10);
        Product galaxy = new Product(             // Создаем товар Galaxy
                "p2", "Galaxy S24", "256GB", new BigDecimal("299999.50"), 5);
        Product macbook = new Product(            // Создаем товар MacBook
                "p3", "MacBook Air", "M2 13\"", new BigDecimal("599999.00"), 3);

        phones.addProduct(iphone);                // Привязываем iPhone к категории Phones
        phones.addProduct(galaxy);                // Привязываем Galaxy к категории Phones
        laptops.addProduct(macbook);              // Привязываем MacBook к категории Laptops

        iphone.addStock(5);                       // Довозим партию iPhone (+5 шт)
        galaxy.applyDiscount(10.0);               // Скидка 10% на Galaxy
        macbook.sellProduct(1);                   // Продаем 1 MacBook (остаток 2)

        phones.displayCategoryInfo();             // Печатаем инфо по категории Phones и продуктам
        laptops.displayCategoryInfo();            // Печатаем инфо по категории Laptops и продуктам
    }
}
