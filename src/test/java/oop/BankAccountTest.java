package oop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class BankAccountTest {
    @Test
    void depositAndWithdrawUpdateBalance() {
        BankAccount account = new BankAccount("Ada", new BigDecimal("10.00"));

        account.deposit(new BigDecimal("2.50"));
        account.withdraw(new BigDecimal("1.25"));

        assertEquals(new BigDecimal("11.25"), account.balance());
    }

    @Test
    void rejectsWithdrawalsAboveBalance() {
        BankAccount account = new BankAccount("Ada", BigDecimal.ONE);

        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(new BigDecimal("2")));
        assertEquals(BigDecimal.ONE, account.balance());
    }
}
