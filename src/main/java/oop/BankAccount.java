package oop;

import java.math.BigDecimal;
import java.util.Objects;

public final class BankAccount {
    private final String owner;
    private BigDecimal balance;

    public BankAccount(String owner, BigDecimal openingBalance) {
        this.owner = Objects.requireNonNull(owner, "owner").strip();
        if (this.owner.isEmpty()) {
            throw new IllegalArgumentException("owner must not be blank");
        }
        this.balance = requireNonNegative(openingBalance, "openingBalance");
    }

    public String owner() {
        return owner;
    }

    public BigDecimal balance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(requirePositive(amount, "amount"));
    }

    public void withdraw(BigDecimal amount) {
        BigDecimal withdrawal = requirePositive(amount, "amount");
        if (withdrawal.compareTo(balance) > 0) {
            throw new IllegalArgumentException("insufficient funds");
        }
        balance = balance.subtract(withdrawal);
    }

    private static BigDecimal requireNonNegative(BigDecimal value, String name) {
        Objects.requireNonNull(value, name);
        if (value.signum() < 0) {
            throw new IllegalArgumentException(name + " must not be negative");
        }
        return value;
    }

    private static BigDecimal requirePositive(BigDecimal value, String name) {
        Objects.requireNonNull(value, name);
        if (value.signum() <= 0) {
            throw new IllegalArgumentException(name + " must be positive");
        }
        return value;
    }
}
