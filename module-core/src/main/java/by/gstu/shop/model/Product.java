package by.gstu.shop.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Товар интернет-магазина.
 */
public class Product {

    private final long id;
    private final String name;
    private final Category category;
    private final BigDecimal price;

    /**
     * Создаёт товар.
     *
     * @param id       уникальный идентификатор товара
     * @param name     название товара
     * @param category категория товара
     * @param price    цена товара
     * @throws IllegalArgumentException если идентификатор отрицательный,
     *                                  название пустое, категория не задана
     *                                  или цена отрицательная
     */
    public Product(long id, String name, Category category, BigDecimal price) {
        if (id < 0) {
            throw new IllegalArgumentException(
                    "Идентификатор товара не может быть отрицательным");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Название товара не может быть пустым");
        }
        if (category == null) {
            throw new IllegalArgumentException("Категория товара не задана");
        }
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException(
                    "Цена товара не может быть отрицательной");
        }
        this.id = id;
        this.name = name.trim();
        this.category = category;
        this.price = price;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        return id == product.id
                && name.equals(product.name)
                && category.equals(product.category)
                && price.compareTo(product.price) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, category, price.stripTrailingZeros());
    }

    @Override
    public String toString() {
        return name + " (" + category.getName() + "), цена " + price;
    }
}
