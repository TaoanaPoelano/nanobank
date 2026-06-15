package com.yottabytes.nanobank.account;

import java.util.Objects;

/**
 * Represents a unique identifier for an Account.
 * <p>
 * This is a value object: immutable, and two instances are considered
 * equal if their underlying values are equal, regardless of identity.
 */
public final class AccountId {

    private final String value;

    /**
     * Creates a new AccountId.
     *
     * @param value the identifier string; must not be null or blank
     * @throws IllegalArgumentException if value is null or blank
     */
    public AccountId(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("AccountId cannot be null or blank");
        }
        this.value = value;
    }

    /**
     * @return the underlying identifier string
     */
    public String getValue() {
        return value;
    }

    /**
     * Two AccountIds are equal if their underlying values are equal.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AccountId)) return false;
        AccountId other = (AccountId) o;
        return value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}