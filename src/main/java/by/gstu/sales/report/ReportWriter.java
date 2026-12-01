package by.gstu.sales.report;

import by.gstu.sales.config.AppConfig;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

/**
 * Выводит готовый отчёт в stdout или в файл.
 */
public class ReportWriter {

    private final PrintStream out;

    /**
     * Создаёт писатель отчёта.
     *
     * @param out поток для служебных сообщений и вывода в stdout
     */
    public ReportWriter(PrintStream out) {
        this.out = Objects.requireNonNull(out, "Поток вывода не задан");
    }

    /**
     * Записывает отчёт согласно конфигурации.
     *
     * @param report текст отчёта
     * @param config конфигурация приложения
     * @throws IOException если не удалось записать файл
     */
    public void write(String report, AppConfig config) throws IOException {
        Objects.requireNonNull(report, "Текст отчёта не задан");
        Objects.requireNonNull(config, "Конфигурация не задана");

        if (config.getOutputTarget() == AppConfig.OutputTarget.STDOUT) {
            out.print(report);
            out.flush();
            return;
        }

        Path path = config.getReportFilePath();
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.writeString(path, report, StandardCharsets.UTF_8);
        out.println("Отчёт сохранён в файл: " + path.toAbsolutePath());
    }
}
