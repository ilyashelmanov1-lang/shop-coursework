package by.gstu.shop.service;

import by.gstu.shop.model.Customer;
import by.gstu.shop.model.Product;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Бизнес-логика интернет-магазина: поиск товаров и фильтрация покупателей.
 */
public class ShopService {

    private final List<Product> products;
    private final List<Customer> customers;

    /**
     * Создаёт сервис над наборами товаров и покупателей.
     *
     * @param products  товары магазина
     * @param customers покупатели магазина
     * @throws NullPointerException если какой-либо из наборов равен {@code null}
     */
    public ShopService(Collection<Product> products,
                       Collection<Customer> customers) {
        this.products = List.copyOf(Objects.requireNonNull(products,
                "Набор товаров не задан"));
        this.customers = List.copyOf(Objects.requireNonNull(customers,
                "Набор покупателей не задан"));
    }

    /**
     * Ищет товары указанной категории без учёта регистра.
     *
     * @param categoryName название категории
     * @return отсортированный по названию список товаров;
     *         пустой список, если категория не задана или ничего не найдено
     */
    public List<Product> findProductsByCategory(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            return List.of();
        }
        String normalized = categoryName.trim();
        return products.stream()
                .filter(product -> product.getCategory().getName()
                        .equalsIgnoreCase(normalized))
                .sorted(Comparator.comparing(Product::getName))
                .collect(Collectors.toList());
    }

    /**
     * Фильтрует покупателей по общей сумме покупок.
     *
     * @param minTotal минимальная сумма покупок (включительно)
     * @return покупатели с суммой не меньше заданной,
     *         отсортированные по убыванию суммы
     * @throws IllegalArgumentException если минимальная сумма не задана
     */
    public List<Customer> filterCustomersByTotalPurchases(BigDecimal minTotal) {
        if (minTotal == null) {
            throw new IllegalArgumentException(
                    "Минимальная сумма покупок не задана");
        }
        return customers.stream()
                .filter(customer -> customer.getTotalPurchases()
                        .compareTo(minTotal) >= 0)
                .sorted(Comparator.comparing(Customer::getTotalPurchases)
                        .reversed())
                .collect(Collectors.toList());
    }

    /**
     * Возвращает все товары магазина.
     *
     * @return неизменяемый список товаров
     */
    public List<Product> getProducts() {
        return products;
    }

    /**
     * Возвращает всех покупателей магазина.
     *
     * @return неизменяемый список покупателей
     */
    public List<Customer> getCustomers() {
        return customers;
    }

    /**
     * Возвращает названия всех категорий в алфавитном порядке.
     *
     * @return список уникальных названий категорий
     */
    public List<String> getCategoryNames() {
        return products.stream()
                .map(product -> product.getCategory().getName())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
