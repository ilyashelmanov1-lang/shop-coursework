package by.gstu.shop.service;

import by.gstu.shop.model.Category;
import by.gstu.shop.model.Customer;
import by.gstu.shop.model.Product;

import java.math.BigDecimal;
import java.util.List;

/**
 * Демонстрационный набор данных для консольного приложения.
 */
public final class DemoData {

    private DemoData() {
    }

    /**
     * Возвращает демонстрационные категории.
     *
     * @return список категорий
     */
    public static List<Category> categories() {
        return List.of(
                new Category(1, "Электроника"),
                new Category(2, "Книги"),
                new Category(3, "Одежда"),
                new Category(4, "Спорт")
        );
    }

    /**
     * Возвращает демонстрационные товары.
     *
     * @return список товаров
     */
    public static List<Product> products() {
        List<Category> categories = categories();
        return List.of(
                new Product(1, "Ноутбук Lenovo IdeaPad",
                        categories.get(0), new BigDecimal("2499.00")),
                new Product(2, "Смартфон Samsung Galaxy",
                        categories.get(0), new BigDecimal("1199.50")),
                new Product(3, "Наушники Sony",
                        categories.get(0), new BigDecimal("349.90")),
                new Product(4, "Java. Полное руководство",
                        categories.get(1), new BigDecimal("129.00")),
                new Product(5, "Чистый код",
                        categories.get(1), new BigDecimal("89.90")),
                new Product(6, "Куртка зимняя",
                        categories.get(2), new BigDecimal("259.00")),
                new Product(7, "Кроссовки беговые",
                        categories.get(3), new BigDecimal("319.00")),
                new Product(8, "Гантели 10 кг",
                        categories.get(3), new BigDecimal("149.00"))
        );
    }

    /**
     * Возвращает демонстрационных покупателей.
     *
     * @return список покупателей
     */
    public static List<Customer> customers() {
        return List.of(
                new Customer(1, "Иванов Иван Иванович",
                        "ivanov@example.com", new BigDecimal("3200.00")),
                new Customer(2, "Петрова Анна Сергеевна",
                        "petrova@example.com", new BigDecimal("780.50")),
                new Customer(3, "Сидоров Пётр Алексеевич",
                        "sidorov@example.com", new BigDecimal("150.00")),
                new Customer(4, "Кузнецова Мария Олеговна",
                        "kuznetsova@example.com", new BigDecimal("5400.00")),
                new Customer(5, "Смирнов Дмитрий Павлович",
                        "smirnov@example.com", new BigDecimal("999.99"))
        );
    }
}
