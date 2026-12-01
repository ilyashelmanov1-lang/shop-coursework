package by.gstu.sales.service;

import by.gstu.sales.model.Sale;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SalesAnalyzerTest {

    private final SalesAnalyzer analyzer = new SalesAnalyzer();

    private static Sale sale(String id, String amount, String region,
                             String productId) {
        return new Sale(id, LocalDate.of(2025, 10, 10), productId,
                new BigDecimal(amount), region);
    }

    private static List<Sale> sales() {
        return List.of(
                sale("1001", "150.00", "North", "P-123"),
                sale("1002", "20.50", "South", "P-456"),
                sale("1003", "150.00", "West", "P-123"),
                sale("1004", "300.00", "North", "P-789"),
                sale("1005", "10.00", "South", "P-123")
        );
    }

    @Test
    void sumsAmountsByRegion() {
        Map<String, BigDecimal> totals = analyzer.totalByRegion(sales());

        assertEquals(new BigDecimal("450.00"), totals.get("North"));
        assertEquals(new BigDecimal("30.50"), totals.get("South"));
        assertEquals(new BigDecimal("150.00"), totals.get("West"));
        assertEquals(List.of("North", "South", "West"),
                List.copyOf(totals.keySet()));
    }

    @Test
    void returnsEmptyTotalsForEmptyInput() {
        assertTrue(analyzer.totalByRegion(List.of()).isEmpty());
    }

    @Test
    void rejectsNullListForTotals() {
        assertThrows(NullPointerException.class,
                () -> analyzer.totalByRegion(null));
    }

    @Test
    void returnsTopSalesByAmount() {
        List<Sale> top = analyzer.topSales(sales(), 3);

        assertEquals(List.of("1004", "1001", "1003"),
                top.stream().map(Sale::getTransactionId)
                        .collect(Collectors.toList()));
    }

    @Test
    void appliesTopLimit() {
        assertEquals(1, analyzer.topSales(sales(), 1).size());
    }

    @Test
    void returnsEmptyTopForNonPositiveLimit() {
        assertTrue(analyzer.topSales(sales(), 0).isEmpty());
        assertTrue(analyzer.topSales(sales(), -5).isEmpty());
    }

    @Test
    void rejectsNullListForTop() {
        assertThrows(NullPointerException.class,
                () -> analyzer.topSales(null, 5));
    }

    @Test
    void filtersByProductIgnoringCase() {
        List<Sale> filtered = analyzer.filterByProduct(sales(), "p-123");

        assertEquals(List.of("1001", "1003", "1005"),
                filtered.stream().map(Sale::getTransactionId)
                        .collect(Collectors.toList()));
    }

    @Test
    void returnsEmptyFilterForBlankProduct() {
        assertTrue(analyzer.filterByProduct(sales(), null).isEmpty());
        assertTrue(analyzer.filterByProduct(sales(), "  ").isEmpty());
        assertTrue(analyzer.filterByProduct(sales(), "P-000").isEmpty());
    }

    @Test
    void rejectsNullListForFilter() {
        assertThrows(NullPointerException.class,
                () -> analyzer.filterByProduct(null, "P-123"));
    }
}
