package com.yottabytes.nanobank.account;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Production-grade tests should validate both normal behavior and edge cases,
 * ensuring the domain model rejects invalid input and preserves invariants.
 */
class AccountTest {

    @Test
    void cannotCreateAccountWithNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Account(new AccountId("acc-001"), new Money(new BigDecimal("-10.00"), "ZAR"));
        });
    }

    @Test
    void cannotWithdrawMoreThanAvailableBalance() {
        Account account = new Account(
                new AccountId("acc-002"),
                new Money(new BigDecimal("100.00"), "ZAR")
        );

        Money withdrawalAmount = new Money(new BigDecimal("150.00"), "ZAR");

        assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(withdrawalAmount);
        });
    }

    @Test
    void moneyEqualityIsByValueNotReference() {
        Money money1 = new Money(new BigDecimal("50.00"), "ZAR");
        Money money2 = new Money(new BigDecimal("50.00"), "ZAR");

        assertEquals(money1, money2);
        assertNotSame(money1, money2);
    }

    @Test
    void depositIncreasesBalance() {
        Account account = new Account(
                new AccountId("acc-003"),
                new Money(new BigDecimal("100.00"), "ZAR")
        );

        account.deposit(new Money(new BigDecimal("50.00"), "ZAR"));

        assertEquals(new Money(new BigDecimal("150.00"), "ZAR"), account.getBalance());
    }

    @Test
    void withdrawDecreasesBalance() {
        Account account = new Account(
                new AccountId("acc-004"),
                new Money(new BigDecimal("100.00"), "ZAR")
        );

        account.withdraw(new Money(new BigDecimal("30.00"), "ZAR"));

        assertEquals(new Money(new BigDecimal("70.00"), "ZAR"), account.getBalance());
    }
}