package by.gstu.shop.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CategoryTest {

    @Test
    void storesFieldsAndTrimsName() {
        Category category = new Category(1, "  Книги  ");

        assertEquals(1, category.getId());
        assertEquals("Книги", category.getName());
        assertEquals("Книги", category.toString());
    }

    @Test
    void rejectsNegativeId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Category(-1, "Книги"));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Category(1, null));
        assertThrows(IllegalArgumentException.class,
                () -> new Category(1, "   "));
    }

    @Test
    void equalsAndHashCode() {
        Category category = new Category(1, "Книги");

        assertEquals(category, category);
        assertEquals(category, new Category(1, "Книги"));
        assertEquals(category.hashCode(), new Category(1, "Книги").hashCode());
        assertNotEquals(category, null);
        assertNotEquals(category, "Книги");
        assertNotEquals(category, new Category(2, "Книги"));
        assertNotEquals(category, new Category(1, "Спорт"));
    }
}
