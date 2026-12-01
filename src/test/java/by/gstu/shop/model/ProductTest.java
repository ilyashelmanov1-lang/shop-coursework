package by.gstu.shop.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductTest {

    private static final Category CATEGORY = new Category(1, "Книги");

    @Test
    void storesFieldsAndTrimsName() {
        Product product = new Product(1, "  Java  ", CATEGORY,
                new BigDecimal("129.00"));

        assertEquals(1, product.getId());
        assertEquals("Java", product.getName());
        assertEquals(CATEGORY, product.getCategory());
        assertEquals(new BigDecimal("129.00"), product.getPrice());
        assertTrue(product.toString().contains("Java"));
    }

    @Test
    void rejectsNegativeId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(-1, "Java", CATEGORY, BigDecimal.ONE));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, null, CATEGORY, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "  ", CATEGORY, BigDecimal.ONE));
    }

    @Test
    void rejectsNullCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "Java", null, BigDecimal.ONE));
    }

    @Test
    void rejectsNegativeOrNullPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "Java", CATEGORY,
                        new BigDecimal("-1")));
        assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "Java", CATEGORY, null));
    }

    @Test
    void equalsAndHashCode() {
        Product product = new Product(1, "Java", CATEGORY,
                new BigDecimal("129.00"));

        assertEquals(product, product);
        assertEquals(product, new Product(1, "Java", CATEGORY,
                new BigDecimal("129.0")));
        assertEquals(product.hashCode(), new Product(1, "Java", CATEGORY,
                new BigDecimal("129.0")).hashCode());
        assertNotEquals(product, null);
        assertNotEquals(product, "Java");
        assertNotEquals(product, new Product(2, "Java", CATEGORY,
                new BigDecimal("129.00")));
        assertNotEquals(product, new Product(1, "Java 2", CATEGORY,
                new BigDecimal("129.00")));
        assertNotEquals(product, new Product(1, "Java",
                new Category(2, "Спорт"), new BigDecimal("129.00")));
        assertNotEquals(product, new Product(1, "Java", CATEGORY,
                new BigDecimal("130.00")));
    }
}
