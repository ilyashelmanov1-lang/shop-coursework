package by.gstu.shop.ui;

import by.gstu.shop.model.Customer;
import by.gstu.shop.model.Product;
import by.gstu.shop.service.ShopService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Консольный интерфейс приложения интернет-магазина.
 */
public class ConsoleUI {

    private static final String APP_TITLE = "Интернет-магазин (ветка conflict-demo)";

    private final ShopService shopService;
    private final Scanner scanner;

    /**
     * Создаёт интерфейс, использующий стандартный поток ввода.
     *
     * @param shopService сервис магазина
     */
    public ConsoleUI(ShopService shopService) {
        this(shopService, new Scanner(System.in));
    }

    /**
     * Создаёт интерфейс с заданным сканером (удобно для тестов).
     *
     * @param shopService сервис магазина
     * @param scanner     источник пользовательского ввода
     */
    public ConsoleUI(ShopService shopService, Scanner scanner) {
        this.shopService = shopService;
        this.scanner = scanner;
    }

    /**
     * Запускает основной цикл приложения.
     */
    public void run() {
        printHeader();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    searchProductsByCategory();
                    break;
                case "2":
                    filterCustomersByTotal();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Неизвестная команда. Попробуйте ещё раз.");
            }
        }
        System.out.println("До свидания!");
    }

    private void printHeader() {
        System.out.println();
        System.out.println("=== " + APP_TITLE + " ===");
        System.out.println("Учебное консольное приложение");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1. Найти товары по категории");
        System.out.println("2. Отфильтровать покупателей по сумме покупок");
        System.out.println("0. Выход");
        System.out.print("Выберите пункт: ");
    }

    private void searchProductsByCategory() {
        System.out.println("Доступные категории: "
                + String.join(", ", shopService.getCategoryNames()));
        System.out.print("Введите категорию: ");
        String category = scanner.nextLine();
        List<Product> products = shopService.findProductsByCategory(category);

        if (products.isEmpty()) {
            System.out.println("Товары в категории \"" + category.trim()
                    + "\" не найдены.");
            return;
        }

        System.out.printf("%-4s %-30s %-15s %10s%n",
                "ID", "Название", "Категория", "Цена");
        System.out.println("-".repeat(63));
        for (Product product : products) {
            System.out.printf(Locale.ROOT, "%-4d %-30s %-15s %10.2f%n",
                    product.getId(),
                    product.getName(),
                    product.getCategory().getName(),
                    product.getPrice());
        }
        System.out.println("Найдено товаров: " + products.size());
    }

    private void filterCustomersByTotal() {
        System.out.print("Введите минимальную сумму покупок: ");
        String raw = scanner.nextLine().trim().replace(',', '.');
        BigDecimal minTotal;
        try {
            minTotal = new BigDecimal(raw);
        } catch (NumberFormatException exception) {
            System.out.println("Некорректная сумма: " + raw);
            return;
        }

        List<Customer> customers =
                shopService.filterCustomersByTotalPurchases(minTotal);
        if (customers.isEmpty()) {
            System.out.println("Покупатели с суммой покупок не меньше "
                    + minTotal + " не найдены.");
            return;
        }

        System.out.printf("%-4s %-32s %-28s %12s%n",
                "ID", "ФИО", "Email", "Сумма");
        System.out.println("-".repeat(80));
        for (Customer customer : customers) {
            System.out.printf(Locale.ROOT, "%-4d %-32s %-28s %12.2f%n",
                    customer.getId(),
                    customer.getFullName(),
                    customer.getEmail(),
                    customer.getTotalPurchases());
        }
        System.out.println("Найдено покупателей: " + customers.size());
    }
}
