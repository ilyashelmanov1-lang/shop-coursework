package by.gstu.sales.service;

import by.gstu.sales.model.Sale;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Агрегация и фильтрация продаж.
 */
public class SalesAnalyzer {

    /**
     * Считает общую сумму продаж по каждому региону.
     *
     * @param sales транзакции продаж
     * @return суммы по регионам, отсортированные по названию региона
     */
    public Map<String, BigDecimal> totalByRegion(List<Sale> sales) {
        Objects.requireNonNull(sales, "Список продаж не задан");
        Map<String, BigDecimal> totals = new TreeMap<>();
        for (Sale sale : sales) {
            totals.merge(sale.getRegion(), sale.getAmount(), BigDecimal::add);
        }
        return totals;
    }

    /**
     * Возвращает самые дорогие продажи.
     *
     * @param sales транзакции продаж
     * @param limit максимальное количество записей
     * @return продажи по убыванию суммы; при равной сумме — по ID транзакции
     */
    public List<Sale> topSales(List<Sale> sales, int limit) {
        Objects.requireNonNull(sales, "Список продаж не задан");
        if (limit <= 0) {
            return List.of();
        }
        return sales.stream()
                .sorted(Comparator.comparing(Sale::getAmount).reversed()
                        .thenComparing(Sale::getTransactionId))
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * Фильтрует продажи по идентификатору товара без учёта регистра.
     *
     * @param sales     транзакции продаж
     * @param productId идентификатор товара
     * @return продажи указанного товара в исходном порядке
     */
    public List<Sale> filterByProduct(List<Sale> sales, String productId) {
        Objects.requireNonNull(sales, "Список продаж не задан");
        if (productId == null || productId.trim().isEmpty()) {
            return List.of();
        }
        String normalized = productId.trim();
        return sales.stream()
                .filter(sale -> sale.getProductId()
                        .equalsIgnoreCase(normalized))
                .collect(Collectors.toList());
    }
}
