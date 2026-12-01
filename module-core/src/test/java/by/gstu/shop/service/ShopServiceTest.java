package by.gstu.shop.service;

import by.gstu.shop.model.Category;
import by.gstu.shop.model.Customer;
import by.gstu.shop.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShopServiceTest {

    private static final Category ELECTRONICS =
            new Category(1, "Электроника");
    private static final Category BOOKS = new Category(2, "Книги");

    private static ShopService service() {
        return new ShopService(
                List.of(
                        new Product(1, "Ноутбук", ELECTRONICS,
                                new BigDecimal("2499.00")),
                        new Product(2, "Смартфон", ELECTRONICS,
                                new BigDecimal("1199.50")),
                        new Product(3, "Чистый код", BOOKS,
                                new BigDecimal("89.90"))
                ),
                List.of(
                        new Customer(1, "Иванов Иван", "ivanov@example.com",
                                new BigDecimal("3200.00")),
                        new Customer(2, "Петрова Анна", "petrova@example.com",
                                new BigDecimal("780.50")),
                        new Customer(3, "Сидоров Пётр", "sidorov@example.com",
                                new BigDecimal("150.00"))
                )
        );
    }

    @Test
    void findsProductsByCategoryIgnoringCase() {
        List<Product> products =
                service().findProductsByCategory("электроника");

        assertEquals(2, products.size());
        assertEquals(List.of("Ноутбук", "Смартфон"),
                products.stream().map(Product::getName)
                        .collect(Collectors.toList()));
    }

    @Test
    void trimsCategoryName() {
        assertEquals(1,
                service().findProductsByCategory("  Книги  ").size());
    }

    @Test
    void returnsEmptyListForUnknownCategory() {
        assertTrue(service().findProductsByCategory("Мебель").isEmpty());
    }

    @Test
    void returnsEmptyListForNullOrBlankCategory() {
        assertTrue(service().findProductsByCategory(null).isEmpty());
        assertTrue(service().findProductsByCategory("   ").isEmpty());
    }

    @Test
    void filtersCustomersInclusivelyAndSortsDescending() {
        List<Customer> customers = service()
                .filterCustomersByTotalPurchases(new BigDecimal("780.50"));

        assertEquals(List.of("Иванов Иван", "Петрова Анна"),
                customers.stream().map(Customer::getFullName)
                        .collect(Collectors.toList()));
    }

    @Test
    void returnsAllCustomersForZeroThreshold() {
        assertEquals(3, service()
                .filterCustomersByTotalPurchases(BigDecimal.ZERO).size());
    }

    @Test
    void returnsEmptyListWhenNobodyMatches() {
        assertTrue(service()
                .filterCustomersByTotalPurchases(new BigDecimal("10000"))
                .isEmpty());
    }

    @Test
    void rejectsNullThreshold() {
        assertThrows(IllegalArgumentException.class,
                () -> service().filterCustomersByTotalPurchases(null));
    }

    @Test
    void returnsUniqueSortedCategoryNames() {
        assertEquals(List.of("Книги", "Электроника"),
                service().getCategoryNames());
    }

    @Test
    void rejectsNullCollections() {
        assertThrows(NullPointerException.class,
                () -> new ShopService(null, List.of()));
        assertThrows(NullPointerException.class,
                () -> new ShopService(List.of(), null));
    }
}
