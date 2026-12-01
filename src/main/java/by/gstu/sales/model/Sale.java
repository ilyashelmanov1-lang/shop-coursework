package by.gstu.sales.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Одна транзакция продажи из CSV-файла.
 */
public final class Sale {

    private final String transactionId;
    private final LocalDate date;
    private final String productId;
    private final BigDecimal amount;
    private final String region;

    /**
     * Создаёт транзакцию продажи.
     *
     * @param transactionId идентификатор транзакции
     * @param date          дата продажи
     * @param productId     идентификатор товара
     * @param amount        сумма продажи
     * @param region        регион продажи
     * @throws IllegalArgumentException если обязательное поле не задано
     */
    public Sale(String transactionId, LocalDate date, String productId,
                BigDecimal amount, String region) {
        this.transactionId = requireText(transactionId, "transactionId");
        this.date = Objects.requireNonNull(date, "Дата продажи не задана");
        this.productId = requireText(productId, "productId");
        this.amount = Objects.requireNonNull(amount, "Сумма продажи не задана");
        this.region = requireText(region, "region");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Поле " + field + " не может быть пустым");
        }
        return value.trim();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getProductId() {
        return productId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getRegion() {
        return region;
    }

    /**
     * Возвращает транзакцию в формате CSV.
     *
     * @param separator разделитель колонок
     * @return строка CSV
     */
    public String toCsv(char separator) {
        return String.join(String.valueOf(separator),
                transactionId,
                date.toString(),
                productId,
                amount.toPlainString(),
                region);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Sale)) {
            return false;
        }
        Sale sale = (Sale) other;
        return transactionId.equals(sale.transactionId)
                && date.equals(sale.date)
                && productId.equals(sale.productId)
                && amount.compareTo(sale.amount) == 0
                && region.equals(sale.region);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId, date, productId,
                amount.stripTrailingZeros(), region);
    }

    @Override
    public String toString() {
        return "Sale{" + transactionId + ", " + date + ", " + productId
                + ", " + amount + ", " + region + '}';
    }
}
