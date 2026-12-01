package by.gstu.sales.report;

import by.gstu.sales.config.AppConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReportWriterTest {

    @TempDir
    Path tempDir;

    @Test
    void writesToStandardOutput() throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        ReportWriter writer = new ReportWriter(
                new PrintStream(buffer, true, StandardCharsets.UTF_8));
        AppConfig config = new AppConfig(Path.of("sales.csv"), "P-1", 3, ',',
                AppConfig.OutputTarget.STDOUT, null);

        writer.write("report body", config);

        assertEquals("report body",
                buffer.toString(StandardCharsets.UTF_8));
    }

    @Test
    void writesToFileAndCreatesDirectories() throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        ReportWriter writer = new ReportWriter(
                new PrintStream(buffer, true, StandardCharsets.UTF_8));
        Path reportPath = tempDir.resolve("nested").resolve("report.txt");
        AppConfig config = new AppConfig(Path.of("sales.csv"), "P-1", 3, ',',
                AppConfig.OutputTarget.FILE, reportPath);

        writer.write("file report", config);

        assertEquals("file report",
                Files.readString(reportPath, StandardCharsets.UTF_8));
        assertTrue(buffer.toString(StandardCharsets.UTF_8)
                .contains("Отчёт сохранён в файл"));
    }

    @Test
    void rejectsNullArguments() {
        ReportWriter writer = new ReportWriter(System.out);
        AppConfig config = new AppConfig(Path.of("sales.csv"), "P-1", 3, ',',
                AppConfig.OutputTarget.STDOUT, null);

        assertThrows(NullPointerException.class,
                () -> writer.write(null, config));
        assertThrows(NullPointerException.class,
                () -> writer.write("report", null));
    }

    @Test
    void rejectsNullStream() {
        assertThrows(NullPointerException.class,
                () -> new ReportWriter(null));
    }
}
