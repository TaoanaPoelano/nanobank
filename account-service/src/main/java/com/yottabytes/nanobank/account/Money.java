package com.yottabytes.nanobank.account;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents an amount of money in a specific currency.
 * <p>
 * This is a value object: immutable, and two instances are considered
 * equal if their amount and currency are equal. Money may represent
 * negative amounts (e.g. the result of a subtraction); enforcing
 * business rules like "balance cannot be negative" is the
 * responsibility of classes that use Money, such as {@link Account}.
 */
public final class Money {

    private final BigDecimal amount;
    private final String currency;

    /**
     * Creates a new Money value.
     *
     * @param amount   the monetary amount; must not be null
     * @param currency the currency code (e.g. "ZAR"); must not be null or blank
     * @throws IllegalArgumentException if amount is null, or currency is null/blank
     */
    public Money(BigDecimal amount, String currency) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Currency cannot be null or blank");
        }
        this.amount = amount;
        this.currency = currency;
    }

    /**
     * @return the monetary amount
     */
    public BigDecimal getAmount() {
        return amount;
    }

    /**
     * @return the currency code
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * @return true if this amount is less than zero
     */
    public boolean isNegative() {
        return amount.compareTo(BigDecimal.ZERO) < 0;
    }

    /**
     * Adds another Money value to this one.
     *
     * @param other the amount to add; must be in the same currency
     * @return a new Money representing the sum
     * @throws IllegalArgumentException if currencies differ
     */
    public Money add(Money other) {
        checkSameCurrency(other);
        return new Money(this.amount.add(other.amount), this.currency);
    }

    /**
     * Subtracts another Money value from this one.
     * <p>
     * The result may be negative; callers are responsible for
     * enforcing business rules around negative results.
     *
     * @param other the amount to subtract; must be in the same currency
     * @return a new Money representing the difference
     * @throws IllegalArgumentException if currencies differ
     */
    public Money subtract(Money other) {
        checkSameCurrency(other);
        return new Money(this.amount.subtract(other.amount), this.currency);
    }

    /**
     * Alias for {@link #add(Money)}.
     */
    public Money plus(Money other) {
        return add(other);
    }

    /**
     * Alias for {@link #subtract(Money)}.
     */
    public Money minus(Money other) {
        return subtract(other);
    }

    /**
     * Checks whether this amount is greater than or equal to another.
     *
     * @param other the amount to compare against; must be in the same currency
     * @return true if this amount >= other
     * @throws IllegalArgumentException if currencies differ
     */
    public boolean isGreaterThanOrEqualTo(Money other) {
        checkSameCurrency(other);
        return this.amount.compareTo(other.amount) >= 0;
    }

    /**
     * Ensures another Money value uses the same currency as this one.
     *
     * @throws IllegalArgumentException if currencies differ
     */
    private void checkSameCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch: " + this.currency + " vs " + other.currency);
        }
    }

    /**
     * Two Money values are equal if their amount (numerically) and
     * currency are both equal.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        Money other = (Money) o;
        return amount.compareTo(other.amount) == 0 && currency.equals(other.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), currency);
    }

    @Override
    public String toString() {
        return amount + " " + currency;
    }
}