package by.gstu.sales.config;

import java.nio.file.Path;
import java.util.Objects;

/**
 * Конфигурация приложения, загруженная из файла {@code app.properties}.
 */
public final class AppConfig {

    /**
     * Куда выводить отчёт.
     */
    public enum OutputTarget {
        /** Вывод в стандартный поток. */
        STDOUT,
        /** Вывод в файл. */
        FILE
    }

    private final Path csvInputPath;
    private final String filterProductId;
    private final int topSalesCount;
    private final char csvSeparator;
    private final OutputTarget outputTarget;
    private final Path reportFilePath;

    /**
     * Создаёт конфигурацию.
     *
     * @param csvInputPath    путь к входному CSV
     * @param filterProductId идентификатор товара для фильтрации
     * @param topSalesCount   количество записей в топе
     * @param csvSeparator    разделитель CSV
     * @param outputTarget    способ вывода отчёта
     * @param reportFilePath  путь к файлу отчёта (обязателен для {@code FILE})
     * @throws IllegalArgumentException если параметры некорректны
     */
    public AppConfig(Path csvInputPath, String filterProductId,
                     int topSalesCount, char csvSeparator,
                     OutputTarget outputTarget, Path reportFilePath) {
        this.csvInputPath = Objects.requireNonNull(csvInputPath,
                "Путь к CSV не задан");
        if (filterProductId == null || filterProductId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Идентификатор товара для фильтрации не задан");
        }
        if (topSalesCount <= 0) {
            throw new IllegalArgumentException(
                    "Количество записей в топе должно быть положительным");
        }
        if (csvSeparator == '\n' || csvSeparator == '\r'
                || csvSeparator == '"') {
            throw new IllegalArgumentException(
                    "Недопустимый разделитель CSV");
        }
        this.filterProductId = filterProductId.trim();
        this.topSalesCount = topSalesCount;
        this.csvSeparator = csvSeparator;
        this.outputTarget = Objects.requireNonNull(outputTarget,
                "Способ вывода не задан");
        if (outputTarget == OutputTarget.FILE && reportFilePath == null) {
            throw new IllegalArgumentException(
                    "Для вывода в файл не задан report.file.path");
        }
        this.reportFilePath = reportFilePath;
    }

    public Path getCsvInputPath() {
        return csvInputPath;
    }

    public String getFilterProductId() {
        return filterProductId;
    }

    public int getTopSalesCount() {
        return topSalesCount;
    }

    public char getCsvSeparator() {
        return csvSeparator;
    }

    public OutputTarget getOutputTarget() {
        return outputTarget;
    }

    public Path getReportFilePath() {
        return reportFilePath;
    }
}
