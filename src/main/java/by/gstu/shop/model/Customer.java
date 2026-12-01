package by.gstu.shop.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Покупатель интернет-магазина.
 */
public class Customer {

    private final long id;
    private final String fullName;
    private final String email;
    private final BigDecimal totalPurchases;

    /**
     * Создаёт покупателя.
     *
     * @param id             уникальный идентификатор покупателя
     * @param fullName       ФИО покупателя
     * @param email          адрес электронной почты
     * @param totalPurchases общая сумма покупок
     * @throws IllegalArgumentException если идентификатор отрицательный,
     *                                  ФИО или email пустые, сумма отрицательная
     */
    public Customer(long id, String fullName, String email,
                    BigDecimal totalPurchases) {
        if (id < 0) {
            throw new IllegalArgumentException(
                    "Идентификатор покупателя не может быть отрицательным");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "ФИО покупателя не может быть пустым");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Email покупателя не может быть пустым");
        }
        if (totalPurchases == null || totalPurchases.signum() < 0) {
            throw new IllegalArgumentException(
                    "Сумма покупок не может быть отрицательной");
        }
        this.id = id;
        this.fullName = fullName.trim();
        this.email = email.trim();
        this.totalPurchases = totalPurchases;
    }

    public long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public BigDecimal getTotalPurchases() {
        return totalPurchases;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Customer)) {
            return false;
        }
        Customer customer = (Customer) other;
        return id == customer.id
                && fullName.equals(customer.fullName)
                && email.equals(customer.email)
                && totalPurchases.compareTo(customer.totalPurchases) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fullName, email,
                totalPurchases.stripTrailingZeros());
    }

    @Override
    public String toString() {
        return fullName + " <" + email + ">, покупок на " + totalPurchases;
    }
}
