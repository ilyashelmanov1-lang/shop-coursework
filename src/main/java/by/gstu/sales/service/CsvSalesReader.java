package by.gstu.sales.service;

import by.gstu.sales.exception.SalesAppException;
import by.gstu.sales.model.Sale;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Читает транзакции продаж из CSV-файла.
 */
public class CsvSalesReader {

    private static final int COLUMN_COUNT = 5;

    /**
     * Читает CSV-файл с колонками
     * {@code TransactionID,Date,ProductID,Amount,Region}.
     *
     * @param path      путь к CSV-файлу
     * @param separator разделитель колонок
     * @return список транзакций
     * @throws IOException       если файл не удалось прочитать
     * @throws SalesAppException если файл отсутствует или содержит
     *                           некорректные строки
     */
    public List<Sale> read(Path path, char separator) throws IOException {
        if (path == null) {
            throw new SalesAppException("Путь к CSV-файлу не задан");
        }
        if (!Files.isRegularFile(path)) {
            throw new SalesAppException("CSV-файл не найден: " + path);
        }

        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Sale> sales = new ArrayList<>();
        boolean headerChecked = false;

        for (int index = 0; index < lines.size(); index++) {
            String line = lines.get(index);
            if (index == 0) {
                line = stripBom(line);
            }
            if (line.trim().isEmpty()) {
                continue;
            }

            List<String> fields = parseLine(line, separator, index + 1);
            if (!headerChecked) {
                headerChecked = true;
                if ("TransactionID".equalsIgnoreCase(fields.get(0).trim())) {
                    continue;
                }
            }
            if (fields.size() != COLUMN_COUNT) {
                throw new SalesAppException("Строка " + (index + 1)
                        + ": ожидается " + COLUMN_COUNT
                        + " колонок, найдено " + fields.size());
            }
            sales.add(parseSale(fields, index + 1));
        }
        return List.copyOf(sales);
    }

    private static Sale parseSale(List<String> fields, int lineNumber) {
        try {
            return new Sale(
                    fields.get(0),
                    LocalDate.parse(fields.get(1).trim()),
                    fields.get(2),
                    new BigDecimal(fields.get(3).trim()),
                    fields.get(4));
        } catch (DateTimeParseException | IllegalArgumentException exception) {
            throw new SalesAppException("Строка " + lineNumber
                    + ": " + exception.getMessage(), exception);
        }
    }

    private static String stripBom(String line) {
        if (!line.isEmpty() && line.charAt(0) == '\uFEFF') {
            return line.substring(1);
        }
        return line;
    }

    private static List<String> parseLine(String line, char separator,
                                          int lineNumber) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int index = 0; index < line.length(); index++) {
            char symbol = line.charAt(index);
            if (inQuotes) {
                if (symbol == '"') {
                    if (index + 1 < line.length()
                            && line.charAt(index + 1) == '"') {
                        current.append('"');
                        index++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    current.append(symbol);
                }
            } else if (symbol == '"') {
                inQuotes = true;
            } else if (symbol == separator) {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(symbol);
            }
        }

        if (inQuotes) {
            throw new SalesAppException("Строка " + lineNumber
                    + ": незакрытая кавычка");
        }
        fields.add(current.toString());
        return fields;
    }
}
