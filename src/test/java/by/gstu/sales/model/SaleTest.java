package by.gstu.sales.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SaleTest {

    private Sale sale() {
        return new Sale("1001", LocalDate.of(2025, 10, 10),
                "P-123", new BigDecimal("150.00"), "North");
    }

    @Test
    void storesAllFields() {
        Sale sale = sale();
        assertEquals("1001", sale.getTransactionId());
        assertEquals(LocalDate.of(2025, 10, 10), sale.getDate());
        assertEquals("P-123", sale.getProductId());
        assertEquals(new BigDecimal("150.00"), sale.getAmount());
        assertEquals("North", sale.getRegion());
    }

    @Test
    void rejectsBlankTextFields() {
        assertThrows(IllegalArgumentException.class, () -> new Sale(
                " ", LocalDate.now(), "P-1", BigDecimal.ONE, "North"));
        assertThrows(IllegalArgumentException.class, () -> new Sale(
                "1", LocalDate.now(), null, BigDecimal.ONE, "North"));
        assertThrows(IllegalArgumentException.class, () -> new Sale(
                "1", LocalDate.now(), "P-1", BigDecimal.ONE, ""));
    }

    @Test
    void rejectsNullDateAndAmount() {
        assertThrows(NullPointerException.class, () -> new Sale(
                "1", null, "P-1", BigDecimal.ONE, "North"));
        assertThrows(NullPointerException.class, () -> new Sale(
                "1", LocalDate.now(), "P-1", null, "North"));
    }

    @Test
    void equalsAndHashCodeUseAllFields() {
        Sale first = sale();
        Sale second = new Sale("1001", LocalDate.of(2025, 10, 10),
                "P-123", new BigDecimal("150.0"), "North");
        assertEquals(first, first);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertNotEquals(first, null);
        assertNotEquals(first, "1001");
        assertNotEquals(first, new Sale("1002", LocalDate.of(2025, 10, 10),
                "P-123", new BigDecimal("150.00"), "North"));
        assertNotEquals(first, new Sale("1001", LocalDate.of(2025, 10, 11),
                "P-123", new BigDecimal("150.00"), "North"));
        assertNotEquals(first, new Sale("1001", LocalDate.of(2025, 10, 10),
                "P-124", new BigDecimal("150.00"), "North"));
        assertNotEquals(first, new Sale("1001", LocalDate.of(2025, 10, 10),
                "P-123", new BigDecimal("151.00"), "North"));
        assertNotEquals(first, new Sale("1001", LocalDate.of(2025, 10, 10),
                "P-123", new BigDecimal("150.00"), "South"));
    }

    @Test
    void convertsToCsvWithGivenSeparator() {
        assertEquals("1001;2025-10-10;P-123;150.00;North",
                sale().toCsv(';'));
        assertEquals("1001,2025-10-10,P-123,150.00,North",
                sale().toCsv(','));
    }

    @Test
    void toStringContainsTransactionId() {
        assertTrue(sale().toString().contains("1001"));
    }
}
