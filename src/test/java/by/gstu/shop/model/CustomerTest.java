package by.gstu.shop.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CustomerTest {

    @Test
    void storesFieldsAndTrimsText() {
        Customer customer = new Customer(1, "  Иванов Иван  ",
                "  ivanov@example.com  ", new BigDecimal("3200.00"));

        assertEquals(1, customer.getId());
        assertEquals("Иванов Иван", customer.getFullName());
        assertEquals("ivanov@example.com", customer.getEmail());
        assertEquals(new BigDecimal("3200.00"),
                customer.getTotalPurchases());
        assertTrue(customer.toString().contains("Иванов Иван"));
    }

    @Test
    void rejectsNegativeId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(-1, "Иванов", "i@example.com",
                        BigDecimal.ONE));
    }

    @Test
    void rejectsBlankNameOrEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, null, "i@example.com", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "  ", "i@example.com", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Иванов", null, BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Иванов", "  ", BigDecimal.ONE));
    }

    @Test
    void rejectsNegativeOrNullTotal() {
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Иванов", "i@example.com",
                        new BigDecimal("-1")));
        assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Иванов", "i@example.com", null));
    }

    @Test
    void equalsAndHashCode() {
        Customer customer = new Customer(1, "Иванов", "i@example.com",
                new BigDecimal("100.00"));

        assertEquals(customer, customer);
        assertEquals(customer, new Customer(1, "Иванов", "i@example.com",
                new BigDecimal("100.0")));
        assertEquals(customer.hashCode(), new Customer(1, "Иванов",
                "i@example.com", new BigDecimal("100.0")).hashCode());
        assertNotEquals(customer, null);
        assertNotEquals(customer, "Иванов");
        assertNotEquals(customer, new Customer(2, "Иванов", "i@example.com",
                new BigDecimal("100.00")));
        assertNotEquals(customer, new Customer(1, "Петров", "i@example.com",
                new BigDecimal("100.00")));
        assertNotEquals(customer, new Customer(1, "Иванов", "p@example.com",
                new BigDecimal("100.00")));
        assertNotEquals(customer, new Customer(1, "Иванов", "i@example.com",
                new BigDecimal("101.00")));
    }
}
