package com.yottabytes.nanobank.account;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Account} and its collaborators
 * {@link AccountId} and {@link Money}.
 */
class AccountTest {

    /**
     * An Account cannot be created with a negative opening balance.
     */
    @Test
    void cannotCreateAccountWithNegativeBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Account(new AccountId("acc-001"), new Money(new BigDecimal("-10.00"), "ZAR"));
        });
    }

    /**
     * Withdrawing more than the current balance throws an exception
     * and leaves the balance unchanged.
     */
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

    /**
     * Two Money instances with the same amount and currency are equal
     * by value, even though they are different objects in memory.
     */
    @Test
    void moneyEqualityIsByValueNotReference() {
        Money money1 = new Money(new BigDecimal("50.00"), "ZAR");
        Money money2 = new Money(new BigDecimal("50.00"), "ZAR");

        assertEquals(money1, money2);
        assertNotSame(money1, money2);
    }

    /**
     * Depositing a positive amount increases the account balance.
     */
    @Test
    void depositIncreasesBalance() {
        Account account = new Account(
                new AccountId("acc-003"),
                new Money(new BigDecimal("100.00"), "ZAR")
        );

        account.deposit(new Money(new BigDecimal("50.00"), "ZAR"));

        assertEquals(new Money(new BigDecimal("150.00"), "ZAR"), account.getBalance());
    }

    /**
     * Withdrawing a valid amount decreases the account balance.
     */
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