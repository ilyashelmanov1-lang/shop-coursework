package by.gstu.sales.report;

import by.gstu.sales.model.Sale;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReportFormatterTest {

    private final ReportFormatter formatter = new ReportFormatter();

    private static Sale sale(String id, String amount, String product,
                             String region) {
        return new Sale(id, LocalDate.of(2025, 10, 10), product,
                new BigDecimal(amount), region);
    }

    @Test
    void formatsFullReport() {
        Map<String, BigDecimal> totals = new LinkedHashMap<>();
        totals.put("North", new BigDecimal("150.00"));
        totals.put("South", new BigDecimal("20.5"));

        String report = formatter.format(
                totals,
                List.of(sale("1001", "150.00", "P-123", "North"),
                        sale("1002", "20.50", "P-456", "South")),
                List.of(sale("1001", "150.00", "P-123", "North")),
                "P-123",
                2);

        assertEquals("--- Sales by Region ---\n"
                + "North: 150.00\n"
                + "South: 20.50\n"
                + "\n"
                + "--- Top 2 Sales (ID) ---\n"
                + "1001\n"
                + "1002\n"
                + "\n"
                + "--- Filtered by Product P-123 ---\n"
                + "1001,2025-10-10,P-123,150.00,North\n", report);
    }

    @Test
    void formatsEmptySections() {
        String report = formatter.format(Map.of(), List.of(), List.of(),
                "P-999", 10);

        assertEquals("--- Sales by Region ---\n"
                + "(нет данных)\n"
                + "\n"
                + "--- Top 10 Sales (ID) ---\n"
                + "(нет данных)\n"
                + "\n"
                + "--- Filtered by Product P-999 ---\n"
                + "(нет данных)\n", report);
    }
}
