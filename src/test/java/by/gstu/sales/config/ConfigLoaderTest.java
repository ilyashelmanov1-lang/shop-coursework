package by.gstu.sales.config;

import by.gstu.sales.exception.SalesAppException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConfigLoaderTest {

    @TempDir
    Path tempDir;

    private final ConfigLoader loader = new ConfigLoader();

    private Path write(String content) throws IOException {
        Path file = tempDir.resolve("app.properties");
        Files.writeString(file, content, StandardCharsets.UTF_8);
        return file;
    }

    private static String validProperties() {
        return "csv.input.path=./data/sales.csv\n"
                + "filter.product.id=P-456\n"
                + "report.top.sales.count=10\n"
                + "csv.separator=,\n"
                + "report.output=STDOUT\n";
    }

    @Test
    void loadsFullConfiguration() throws IOException {
        Path file = write(validProperties()
                + "report.file.path=./build/report.txt\n");

        AppConfig config = loader.load(file);

        assertEquals(Path.of("./data/sales.csv"), config.getCsvInputPath());
        assertEquals("P-456", config.getFilterProductId());
        assertEquals(10, config.getTopSalesCount());
        assertEquals(',', config.getCsvSeparator());
        assertEquals(AppConfig.OutputTarget.STDOUT,
                config.getOutputTarget());
        assertEquals(Path.of("./build/report.txt"),
                config.getReportFilePath());
    }

    @Test
    void leavesReportPathEmptyForStdout() throws IOException {
        AppConfig config = loader.load(write(validProperties()));

        assertNull(config.getReportFilePath());
    }

    @Test
    void acceptsFileOutputAndLowerCaseValues() throws IOException {
        Path file = write("csv.input.path=data.csv\n"
                + "filter.product.id=p-1\n"
                + "report.top.sales.count=3\n"
                + "csv.separator=;\n"
                + "report.output=file\n"
                + "report.file.path=out/report.txt\n");

        AppConfig config = loader.load(file);

        assertEquals(AppConfig.OutputTarget.FILE, config.getOutputTarget());
        assertEquals(';', config.getCsvSeparator());
        assertEquals(Path.of("out/report.txt"), config.getReportFilePath());
    }

    @Test
    void rejectsMissingFile() {
        assertThrows(SalesAppException.class,
                () -> loader.load(tempDir.resolve("absent.properties")));
    }

    @Test
    void rejectsNullPath() {
        assertThrows(SalesAppException.class, () -> loader.load(null));
    }

    @Test
    void rejectsMissingRequiredKey() throws IOException {
        Path file = write("csv.input.path=data.csv\n"
                + "filter.product.id=P-1\n"
                + "report.top.sales.count=3\n"
                + "csv.separator=,\n");

        SalesAppException exception = assertThrows(SalesAppException.class,
                () -> loader.load(file));
        assertEquals("В конфигурации отсутствует обязательный параметр: "
                + "report.output", exception.getMessage());
    }

    @Test
    void rejectsNonNumericCount() throws IOException {
        Path file = write(validProperties().replace(
                "report.top.sales.count=10",
                "report.top.sales.count=many"));

        assertThrows(SalesAppException.class, () -> loader.load(file));
    }

    @Test
    void rejectsZeroCount() throws IOException {
        Path file = write(validProperties().replace(
                "report.top.sales.count=10",
                "report.top.sales.count=0"));

        assertThrows(SalesAppException.class, () -> loader.load(file));
    }

    @Test
    void rejectsInvalidSeparator() throws IOException {
        Path file = write(validProperties().replace(
                "csv.separator=,",
                "csv.separator=;;"));

        assertThrows(SalesAppException.class, () -> loader.load(file));
    }

    @Test
    void rejectsUnknownOutputTarget() throws IOException {
        Path file = write(validProperties().replace(
                "report.output=STDOUT",
                "report.output=CONSOLE"));

        assertThrows(SalesAppException.class, () -> loader.load(file));
    }

    @Test
    void rejectsFileOutputWithoutPath() throws IOException {
        Path file = write(validProperties().replace(
                "report.output=STDOUT",
                "report.output=FILE"));

        assertThrows(SalesAppException.class, () -> loader.load(file));
    }

    @Test
    void readsUtf8Values() throws IOException {
        Path file = write(validProperties().replace(
                "filter.product.id=P-456",
                "filter.product.id=Товар-1"));

        assertEquals("Товар-1", loader.load(file).getFilterProductId());
    }
}
