package by.gstu.sales;

import by.gstu.sales.config.AppConfig;
import by.gstu.sales.config.ConfigLoader;
import by.gstu.sales.model.Sale;
import by.gstu.sales.report.ReportFormatter;
import by.gstu.sales.report.ReportWriter;
import by.gstu.sales.service.CsvSalesReader;
import by.gstu.sales.service.SalesAnalyzer;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Точка входа приложения «Агрегатор CSV-данных о продажах».
 */
public final class App {

    private App() {
    }

    /**
     * Запускает приложение.
     *
     * @param args необязательный путь к файлу конфигурации
     *             (по умолчанию {@code app.properties})
     */
    public static void main(String[] args) {
        Path configPath = args.length > 0
                ? Path.of(args[0])
                : Path.of("app.properties");
        try {
            AppConfig config = new ConfigLoader().load(configPath);
            List<Sale> sales = new CsvSalesReader()
                    .read(config.getCsvInputPath(), config.getCsvSeparator());

            SalesAnalyzer analyzer = new SalesAnalyzer();
            Map<String, BigDecimal> totals = analyzer.totalByRegion(sales);
            List<Sale> top = analyzer.topSales(sales,
                    config.getTopSalesCount());
            List<Sale> filtered = analyzer.filterByProduct(sales,
                    config.getFilterProductId());

            String report = new ReportFormatter().format(totals, top, filtered,
                    config.getFilterProductId(), config.getTopSalesCount());
            new ReportWriter(System.out).write(report, config);
        } catch (Exception exception) {
            System.err.println("Ошибка: " + exception.getMessage());
            System.exit(1);
        }
    }
}
