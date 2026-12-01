package by.gstu.sales.service;

import by.gstu.sales.exception.SalesAppException;
import by.gstu.sales.model.Sale;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CsvSalesReaderTest {

    @TempDir
    Path tempDir;

    private final CsvSalesReader reader = new CsvSalesReader();

    private Path write(String content) throws IOException {
        Path file = tempDir.resolve("sales.csv");
        Files.writeString(file, content, StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void readsHeaderAndRows() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,2025-10-10,P-123,150.00,North\n"
                + "1002,2025-10-11,P-456,20.50,South\n");

        List<Sale> sales = reader.read(file, ',');

        assertEquals(2, sales.size());
        assertEquals(new Sale("1001", LocalDate.of(2025, 10, 10),
                "P-123", new BigDecimal("150.00"), "North"), sales.get(0));
        assertEquals(new Sale("1002", LocalDate.of(2025, 10, 11),
                "P-456", new BigDecimal("20.50"), "South"), sales.get(1));
    }

    @Test
    void readsSemicolonSeparatedFile() throws IOException {
        Path file = write("TransactionID;Date;ProductID;Amount;Region\n"
                + "1001;2025-10-10;P-123;150.00;North\n");

        List<Sale> sales = reader.read(file, ';');

        assertEquals(1, sales.size());
        assertEquals("North", sales.get(0).getRegion());
    }

    @Test
    void supportsQuotedValuesWithSeparator() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,2025-10-10,P-123,150.00,\"North, West\"\n");

        List<Sale> sales = reader.read(file, ',');

        assertEquals("North, West", sales.get(0).getRegion());
    }

    @Test
    void supportsEscapedQuotes() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,2025-10-10,P-123,150.00,\"North \"\"West\"\"\"\n");

        List<Sale> sales = reader.read(file, ',');

        assertEquals("North \"West\"", sales.get(0).getRegion());
    }

    @Test
    void skipsBomAndBlankLines() throws IOException {
        Path file = write("\uFEFFTransactionID,Date,ProductID,Amount,Region\n"
                + "\n"
                + "1001,2025-10-10,P-123,150.00,North\n"
                + "   \n");

        List<Sale> sales = reader.read(file, ',');

        assertEquals(1, sales.size());
    }

    @Test
    void parsesFileWithoutHeader() throws IOException {
        Path file = write("1001,2025-10-10,P-123,150.00,North\n");

        List<Sale> sales = reader.read(file, ',');

        assertEquals(1, sales.size());
        assertEquals("1001", sales.get(0).getTransactionId());
    }

    @Test
    void returnsEmptyListForHeaderOnly() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n");

        assertEquals(List.of(), reader.read(file, ','));
    }

    @Test
    void rejectsMissingFile() {
        assertThrows(SalesAppException.class,
                () -> reader.read(tempDir.resolve("absent.csv"), ','));
    }

    @Test
    void rejectsNullPath() {
        assertThrows(SalesAppException.class, () -> reader.read(null, ','));
    }

    @Test
    void rejectsWrongColumnCount() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,2025-10-10,P-123,150.00\n");

        SalesAppException exception = assertThrows(SalesAppException.class,
                () -> reader.read(file, ','));
        assertEquals("Строка 2: ожидается 5 колонок, найдено 4",
                exception.getMessage());
    }

    @Test
    void rejectsInvalidDate() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,not-a-date,P-123,150.00,North\n");

        assertThrows(SalesAppException.class, () -> reader.read(file, ','));
    }

    @Test
    void rejectsInvalidAmount() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,2025-10-10,P-123,abc,North\n");

        assertThrows(SalesAppException.class, () -> reader.read(file, ','));
    }

    @Test
    void rejectsUnclosedQuote() throws IOException {
        Path file = write("TransactionID,Date,ProductID,Amount,Region\n"
                + "1001,2025-10-10,P-123,150.00,\"North\n");

        assertThrows(SalesAppException.class, () -> reader.read(file, ','));
    }
}
