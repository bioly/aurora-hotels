
package com.aurora.hotels.domain;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

/**
 * Immutable representation of a hotel.
 *
 * This domain object is independent of Spring Boot,
 * persistence mechanisms, REST and MCP.
 *
 * All business invariants are enforced during construction.
 */
public record Hotel(
        String id,
        String name,
        String country,
        String city,
        BigDecimal nightlyRate,
        Currency currency
) {

    /**
     * Compact record constructor.
     *
     * Validation takes place before the record's
     * fields are initialized.
     */
    public Hotel {

        id = requireNonBlank(id, "Hotel ID");
        name = requireNonBlank(name, "Hotel name");
        country = requireNonBlank(country, "Country");
        city = requireNonBlank(city, "City");

        Objects.requireNonNull(
                nightlyRate,
                "Nightly rate must not be null"
        );

        Objects.requireNonNull(
                currency,
                "Currency must not be null"
        );

        if (nightlyRate.signum() <= 0) {
            throw new IllegalArgumentException(
                    "Nightly rate must be greater than zero"
            );
        }
    }

    /**
     * Validates required text and removes
     * leading and trailing whitespace.
     */
    private static String requireNonBlank(
            String value,
            String fieldName
    ) {

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    fieldName + " must not be blank"
            );
        }

        return value.strip();
    }
}
