package by.gstu.sales.config;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppConfigTest {

    private static AppConfig config(Path csvPath, String productId,
                                    int topCount, char separator,
                                    AppConfig.OutputTarget target,
                                    Path reportPath) {
        return new AppConfig(csvPath, productId, topCount, separator,
                target, reportPath);
    }

    @Test
    void exposesAllValues() {
        AppConfig config = config(Path.of("sales.csv"), "P-1", 5, ';',
                AppConfig.OutputTarget.FILE, Path.of("report.txt"));

        assertEquals(Path.of("sales.csv"), config.getCsvInputPath());
        assertEquals("P-1", config.getFilterProductId());
        assertEquals(5, config.getTopSalesCount());
        assertEquals(';', config.getCsvSeparator());
        assertEquals(AppConfig.OutputTarget.FILE, config.getOutputTarget());
        assertEquals(Path.of("report.txt"), config.getReportFilePath());
    }

    @Test
    void rejectsNullCsvPath() {
        assertThrows(NullPointerException.class, () -> config(null, "P-1", 5,
                ',', AppConfig.OutputTarget.STDOUT, null));
    }

    @Test
    void rejectsBlankProductId() {
        assertThrows(IllegalArgumentException.class, () -> config(
                Path.of("sales.csv"), " ", 5, ',',
                AppConfig.OutputTarget.STDOUT, null));
    }

    @Test
    void rejectsNonPositiveTopCount() {
        assertThrows(IllegalArgumentException.class, () -> config(
                Path.of("sales.csv"), "P-1", 0, ',',
                AppConfig.OutputTarget.STDOUT, null));
    }

    @Test
    void rejectsInvalidSeparators() {
        assertThrows(IllegalArgumentException.class, () -> config(
                Path.of("sales.csv"), "P-1", 5, '\n',
                AppConfig.OutputTarget.STDOUT, null));
        assertThrows(IllegalArgumentException.class, () -> config(
                Path.of("sales.csv"), "P-1", 5, '"',
                AppConfig.OutputTarget.STDOUT, null));
    }

    @Test
    void rejectsNullOutputTarget() {
        assertThrows(NullPointerException.class, () -> config(
                Path.of("sales.csv"), "P-1", 5, ',', null, null));
    }

    @Test
    void rejectsFileOutputWithoutPath() {
        assertThrows(IllegalArgumentException.class, () -> config(
                Path.of("sales.csv"), "P-1", 5, ',',
                AppConfig.OutputTarget.FILE, null));
    }
}
