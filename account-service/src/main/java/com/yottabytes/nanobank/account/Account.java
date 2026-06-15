package com.yottabytes.nanobank.account;

import java.util.Objects;

/**
 * Represents a bank account with an identifier and a balance.
 * <p>
 * Unlike {@link AccountId} and {@link Money}, Account is a mutable
 * entity: its balance changes over time as deposits and withdrawals
 * are made. Account is responsible for enforcing the rule that the
 * balance can never be negative.
 */
public class Account {

    private final AccountId id;
    private Money balance;

    /**
     * Creates a new Account with an opening balance.
     *
     * @param id      the account's identifier; must not be null
     * @param balance the opening balance; must not be null or negative
     * @throws IllegalArgumentException if id is null, balance is null,
     *                                   or balance is negative
     */
    public Account(AccountId id, Money balance) {
        if (id == null) {
            throw new IllegalArgumentException("AccountId cannot be null");
        }
        if (balance == null) {
            throw new IllegalArgumentException("Balance cannot be null");
        }
        if (balance.isNegative()) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.id = id;
        this.balance = balance;
    }

    /**
     * @return this account's identifier
     */
    public AccountId getId() {
        return id;
    }

    /**
     * @return the current balance
     */
    public Money getBalance() {
        return balance;
    }

    /**
     * Increases the balance by the given amount.
     *
     * @param amount the amount to deposit; must not be null or negative
     * @throws IllegalArgumentException if amount is null or negative
     */
    public void deposit(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Deposit amount cannot be null");
        }
        if (amount.isNegative()) {
            throw new IllegalArgumentException("Deposit amount cannot be negative");
        }
        this.balance = this.balance.plus(amount);
    }

    /**
     * Decreases the balance by the given amount.
     *
     * @param amount the amount to withdraw; must not be null or negative,
     *                and must not exceed the current balance
     * @throws IllegalArgumentException if amount is null, negative,
     *                                   or would result in a negative balance
     */
    public void withdraw(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Withdrawal amount cannot be null");
        }
        if (amount.isNegative()) {
            throw new IllegalArgumentException("Withdrawal amount cannot be negative");
        }
        Money result = this.balance.minus(amount);
        if (result.isNegative()) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        this.balance = result;
    }

    /**
     * Two Accounts are equal if their id and balance are both equal.
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Account other)) {
            return false;
        }
        return id.equals(other.id) && balance.equals(other.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, balance);
    }

    @Override
    public String toString() {
        return "Account{" + "id=" + id + ", balance=" + balance + '}';
    }
}