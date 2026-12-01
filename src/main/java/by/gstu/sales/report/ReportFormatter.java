package by.gstu.sales.report;

import by.gstu.sales.model.Sale;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Формирует текстовый отчёт о продажах.
 */
public class ReportFormatter {

    /**
     * Формирует отчёт по регионам, топу продаж и фильтру по товару.
     *
     * @param totalsByRegion суммы продаж по регионам
     * @param topSales       самые дорогие продажи
     * @param filtered       продажи выбранного товара
     * @param productId      идентификатор товара для фильтрации
     * @param topCount       количество записей в топе (для заголовка)
     * @return текст отчёта
     */
    public String format(Map<String, BigDecimal> totalsByRegion,
                         List<Sale> topSales,
                         List<Sale> filtered,
                         String productId,
                         int topCount) {
        StringBuilder report = new StringBuilder();

        report.append("--- Sales by Region ---\n");
        if (totalsByRegion.isEmpty()) {
            report.append("(нет данных)\n");
        } else {
            totalsByRegion.forEach((region, total) -> report
                    .append(region)
                    .append(": ")
                    .append(formatAmount(total))
                    .append('\n'));
        }

        report.append('\n')
                .append("--- Top ")
                .append(topCount)
                .append(" Sales (ID) ---\n");
        if (topSales.isEmpty()) {
            report.append("(нет данных)\n");
        } else {
            topSales.forEach(sale -> report
                    .append(sale.getTransactionId())
                    .append('\n'));
        }

        report.append('\n')
                .append("--- Filtered by Product ")
                .append(productId)
                .append(" ---\n");
        if (filtered.isEmpty()) {
            report.append("(нет данных)\n");
        } else {
            filtered.forEach(sale -> report
                    .append(sale.toCsv(','))
                    .append('\n'));
        }

        return report.toString();
    }

    private static String formatAmount(BigDecimal amount) {
        return String.format(Locale.US, "%.2f", amount);
    }
}
