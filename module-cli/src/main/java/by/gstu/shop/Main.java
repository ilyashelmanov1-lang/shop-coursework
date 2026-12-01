package by.gstu.shop;

import by.gstu.shop.service.DemoData;
import by.gstu.shop.service.ShopService;
import by.gstu.shop.ui.ConsoleUI;

/**
 * Точка входа консольного приложения интернет-магазина.
 */
public final class Main {

    private Main() {
    }

    /**
     * Запускает приложение.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        ShopService shopService = new ShopService(
                DemoData.products(), DemoData.customers());
        new ConsoleUI(shopService).run();
    }
}
