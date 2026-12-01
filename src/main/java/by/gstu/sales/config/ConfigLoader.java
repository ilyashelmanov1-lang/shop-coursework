package by.gstu.sales.config;

import by.gstu.sales.exception.SalesAppException;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Properties;

/**
 * Загружает {@link AppConfig} из файла свойств.
 */
public class ConfigLoader {

    /**
     * Загружает конфигурацию из указанного файла.
     *
     * @param configPath путь к {@code app.properties}
     * @return загруженная конфигурация
     * @throws IOException        если файл не удалось прочитать
     * @throws SalesAppException  если файл отсутствует или содержит
     *                            некорректные значения
     */
    public AppConfig load(Path configPath) throws IOException {
        if (configPath == null) {
            throw new SalesAppException("Путь к файлу конфигурации не задан");
        }
        if (!Files.isRegularFile(configPath)) {
            throw new SalesAppException(
                    "Файл конфигурации не найден: " + configPath);
        }

        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(configPath,
                StandardCharsets.UTF_8)) {
            properties.load(reader);
        }

        Path csvInputPath = Path.of(required(properties, "csv.input.path"));
        String filterProductId = required(properties, "filter.product.id");
        int topSalesCount = parsePositiveInt(
                required(properties, "report.top.sales.count"),
                "report.top.sales.count");
        char separator = parseSeparator(
                required(properties, "csv.separator"));
        AppConfig.OutputTarget outputTarget = parseOutputTarget(
                required(properties, "report.output"));
        Path reportFilePath = null;
        String reportPathValue = properties.getProperty("report.file.path");
        if (reportPathValue != null && !reportPathValue.trim().isEmpty()) {
            reportFilePath = Path.of(reportPathValue.trim());
        }
        if (outputTarget == AppConfig.OutputTarget.FILE
                && reportFilePath == null) {
            throw new SalesAppException(
                    "Для report.output=FILE необходимо задать report.file.path");
        }

        return new AppConfig(csvInputPath, filterProductId, topSalesCount,
                separator, outputTarget, reportFilePath);
    }

    private static String required(Properties properties, String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new SalesAppException(
                    "В конфигурации отсутствует обязательный параметр: " + key);
        }
        return value.trim();
    }

    private static int parsePositiveInt(String value, String key) {
        try {
            int result = Integer.parseInt(value);
            if (result <= 0) {
                throw new SalesAppException(
                        "Параметр " + key + " должен быть положительным");
            }
            return result;
        } catch (NumberFormatException exception) {
            throw new SalesAppException(
                    "Параметр " + key + " должен быть целым числом: " + value,
                    exception);
        }
    }

    private static char parseSeparator(String value) {
        if (value.length() != 1) {
            throw new SalesAppException(
                    "Параметр csv.separator должен состоять из одного символа");
        }
        return value.charAt(0);
    }

    private static AppConfig.OutputTarget parseOutputTarget(String value) {
        try {
            return AppConfig.OutputTarget.valueOf(
                    value.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException exception) {
            throw new SalesAppException(
                    "Параметр report.output должен быть STDOUT или FILE: "
                            + value, exception);
        }
    }
}
