package product;                                  

import java.math.BigDecimal;                      
import category.Category;                           

public class ShopDemo {                           
    public static void main(String[] args) {      
        Category stationery = new Category("c1", "Stationery", "Office supplies");
        Product pen = new Product("p1", "Pen", "Blue ink pen", new BigDecimal("10.00"), 5);
        //Вместо телефонов и ноутбуков теперь канцелярия и ручка — просто другой пример.

        System.out.println("Initial stock status: " + pen.getStockStatus());
        System.out.println(); //Теперь при запуске выводится состояние склада OUT_OF_STOCK LOW IN_STOCK

        //Добавлены тесты «Accepted» и «Rejected»
        // положительные тесты когда данные корректные
        System.out.println("trySetPrice(250.0) = " + pen.trySetPrice(250.0));
        System.out.println("addStock(20) = " + pen.addStock(20));
        System.out.println("New stock status: " + pen.getStockStatus());
        System.out.println();

        // отрицательные тесты когда данные некорректные
        System.out.println("trySetPrice(-1.0) = " + pen.trySetPrice(-1.0));
        System.out.println("trySetName(\"A\") = " + pen.trySetName("A"));
        System.out.println("sellProduct(10000) = " + pen.sellProduct(10000));
        System.out.println("applyDiscount(200) = " + pen.applyDiscount(200));
        // метод (trySetPrice, addStock, sellProduct, applyDiscount) теперь возвращает true или false, и это сразу печатается.
        System.out.println();

        // Category tests
        System.out.println("First addProduct = " + stationery.addProduct(pen));
        System.out.println("Second addProduct (duplicate) = " + stationery.addProduct(pen));
        System.out.println();
        //Теперь проверяется, что повторное добавление того же товара возвращает false.
        //В 2-й лабе просто вызывали addProduct() без проверки результата.

        pen.displayProductInfo();
        stationery.displayCategoryInfo();
    }
}
