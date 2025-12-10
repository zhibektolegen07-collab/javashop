package product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import category.Category;

public class Product {
    protected String id;
    protected String name;
    protected String description;
    protected BigDecimal price;
    protected int quantity;
    protected Category category;

    public Product() {
        this.id = "AUTO";
        this.name = "Unnamed";
        this.description = "";
        this.price = BigDecimal.ZERO;
        this.quantity = 0;
    }

    public Product(String id, String name, double price) {
        this();
        trySetId(id);
        trySetName(name);
        trySetPrice(price);
    }

    public Product(String id, String name, String description, double price, int quantity) {
        this(id, name, price);
        trySetDescription(description);
        trySetQuantity(quantity);
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public Category getCategory() { return category; }

    public boolean trySetId(String id) {
        if (id != null && !id.isBlank()) {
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
        this.category = category;
        return true;
    }

    public BigDecimal calculateTotalValue() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    // -------------------------------
    // Перегруженные методы finalPrice
    // -------------------------------

    // 1) single unit (no policy)
    public BigDecimal finalPrice() {
        return price == null ? BigDecimal.ZERO : price.setScale(2, RoundingMode.HALF_UP);
    }

    // 2) qty units (no policy)
    public BigDecimal finalPrice(int qty) {
        if (qty <= 0 || price == null) return BigDecimal.ZERO;
        return price.multiply(BigDecimal.valueOf(qty)).setScale(2, RoundingMode.HALF_UP);
    }

    // 3) qty + single policy
    public BigDecimal finalPrice(int qty, product.pricing.PricePolicy policy) {
        if (qty <= 0) return BigDecimal.ZERO;
        if (policy == null || !policy.applicableTo(this)) return finalPrice(qty);
        return policy.apply(this, qty).setScale(2, RoundingMode.HALF_UP);
    }

    // 4) qty + list of policies -> choose minimal total price
    public BigDecimal finalPrice(int qty, java.util.List<product.pricing.PricePolicy> policies) {
        if (qty <= 0) return BigDecimal.ZERO;
        if (policies == null || policies.isEmpty()) return finalPrice(qty);
        BigDecimal best = null;
        for (product.pricing.PricePolicy pol : policies) {
            BigDecimal candidate = finalPrice(qty, pol);
            if (best == null || candidate.compareTo(best) < 0) best = candidate;
        }
        return best == null ? BigDecimal.ZERO : best.setScale(2, RoundingMode.HALF_UP);
    }

    // -------------------------------

    @Override
    public String toString() {
        return String.format("Product[id=%s, name=%s, price=%s %s, qty=%d]",
                id, name, price, Category.class, quantity);
    }
    public void displayProductInfo() {
        System.out.println(this);
    }
}
