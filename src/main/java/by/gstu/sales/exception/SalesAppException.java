package by.gstu.sales.exception;

/**
 * Исключение приложения: ошибки конфигурации, чтения CSV и записи отчёта.
 */
public class SalesAppException extends RuntimeException {

    /**
     * Создаёт исключение с сообщением.
     *
     * @param message описание ошибки
     */
    public SalesAppException(String message) {
        super(message);
    }

    /**
     * Создаёт исключение с сообщением и причиной.
     *
     * @param message описание ошибки
     * @param cause   исходное исключение
     */
    public SalesAppException(String message, Throwable cause) {
        super(message, cause);
    }
}
