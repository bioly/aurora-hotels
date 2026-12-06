
package com.aurora.hotels.domain;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Pure unit tests for the Hotel domain model.
 *
 * No Spring application context is required.
 */
class HotelTest {

    private static final Currency USD =
            Currency.getInstance("USD");

    private static final BigDecimal VALID_RATE =
            new BigDecimal("350.00");

    @Test
    void shouldCreateValidHotel() {

        // Arrange and Act
        Hotel hotel = new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                VALID_RATE,
                USD
        );

        // Assert
        assertThat(hotel.id()).isEqualTo("H001");
        assertThat(hotel.name()).isEqualTo("Aurora Bali");
        assertThat(hotel.country()).isEqualTo("Indonesia");
        assertThat(hotel.city()).isEqualTo("Ubud");

        assertThat(hotel.nightlyRate())
                .isEqualByComparingTo("350.00");

        assertThat(hotel.currency()).isEqualTo(USD);
    }

    @Test
    void shouldRemoveSurroundingWhitespace() {

        Hotel hotel = new Hotel(
                " H001 ",
                " Aurora Bali ",
                " Indonesia ",
                " Ubud ",
                VALID_RATE,
                USD
        );

        assertThat(hotel.id()).isEqualTo("H001");
        assertThat(hotel.name()).isEqualTo("Aurora Bali");
        assertThat(hotel.country()).isEqualTo("Indonesia");
        assertThat(hotel.city()).isEqualTo("Ubud");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidHotelId(String invalidId) {

        assertThatThrownBy(() -> new Hotel(
                invalidId,
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                VALID_RATE,
                USD
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Hotel ID must not be blank");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidHotelName(String invalidName) {

        assertThatThrownBy(() -> new Hotel(
                "H001",
                invalidName,
                "Indonesia",
                "Ubud",
                VALID_RATE,
                USD
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Hotel name must not be blank");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidCountry(String invalidCountry) {

        assertThatThrownBy(() -> new Hotel(
                "H001",
                "Aurora Bali",
                invalidCountry,
                "Ubud",
                VALID_RATE,
                USD
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Country must not be blank");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidCity(String invalidCity) {

        assertThatThrownBy(() -> new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                invalidCity,
                VALID_RATE,
                USD
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("City must not be blank");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "0.00", "-1.00", "-350.00"})
    void shouldRejectNonPositiveNightlyRate(
            String invalidRate
    ) {

        assertThatThrownBy(() -> new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                new BigDecimal(invalidRate),
                USD
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "Nightly rate must be greater than zero"
                );
    }

    @Test
    void shouldRejectNullNightlyRate() {

        assertThatThrownBy(() -> new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                null,
                USD
        ))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("Nightly rate must not be null");
    }

    @Test
    void shouldRejectNullCurrency() {

        assertThatThrownBy(() -> new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                VALID_RATE,
                null
        ))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("Currency must not be null");
    }

    @Test
    void shouldProvideComponentBasedEquality() {

        Hotel first = new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                VALID_RATE,
                USD
        );

        Hotel second = new Hotel(
                "H001",
                "Aurora Bali",
                "Indonesia",
                "Ubud",
                VALID_RATE,
                USD
        );

        assertThat(first).isNotSameAs(second);
        assertThat(first).isEqualTo(second);

        assertThat(first.hashCode())
                .isEqualTo(second.hashCode());
    }
}
