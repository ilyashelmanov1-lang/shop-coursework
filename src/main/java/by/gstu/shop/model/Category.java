package by.gstu.shop.model;

import java.util.Objects;

/**
 * Категория товаров интернет-магазина.
 */
public class Category {

    private final long id;
    private final String name;

    /**
     * Создаёт категорию.
     *
     * @param id   уникальный идентификатор категории
     * @param name название категории
     * @throws IllegalArgumentException если идентификатор отрицательный
     *                                  или название пустое
     */
    public Category(long id, String name) {
        if (id < 0) {
            throw new IllegalArgumentException(
                    "Идентификатор категории не может быть отрицательным");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Название категории не может быть пустым");
        }
        this.id = id;
        this.name = name.trim();
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Category)) {
            return false;
        }
        Category category = (Category) other;
        return id == category.id && name.equals(category.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return name;
    }
}
