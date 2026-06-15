package com.yottabytes.nanobank.account;

import java.util.Objects;

public class Account {

    private final AccountId id;
    private Money balance;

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

    public AccountId getId() {
        return id;
    }

    public Money getBalance() {
        return balance;
    }

    public void deposit(Money amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Deposit amount cannot be null");
        }
        if (amount.isNegative()) {
            throw new IllegalArgumentException("Deposit amount cannot be negative");
        }
        this.balance = this.balance.plus(amount);
    }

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