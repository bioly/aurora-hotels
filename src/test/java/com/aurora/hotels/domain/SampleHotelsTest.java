
package com.aurora.hotels.domain;

import java.util.Currency;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Verifies the consistency and immutability
 * of the fictional hotel catalogue.
 */
class SampleHotelsTest {

    @Test
    void shouldContainFiveHotels() {

        List<Hotel> hotels = SampleHotels.all();

        assertThat(hotels).hasSize(5);
    }

    @Test
    void shouldContainUniqueHotelIds() {

        List<Hotel> hotels = SampleHotels.all();

        assertThat(hotels)
                .extracting(Hotel::id)
                .doesNotHaveDuplicates();
    }

    @Test
    void shouldContainTwoHotelsInThailand() {

        List<Hotel> hotels = SampleHotels.all();

        assertThat(hotels)
                .filteredOn(
                        hotel -> hotel.country()
                                .equals("Thailand")
                )
                .extracting(Hotel::name)
                .containsExactlyInAnyOrder(
                        "Aurora Phuket",
                        "Aurora Bangkok"
                );
    }

    @Test
    void shouldUseUsdForAllSampleHotels() {

        Currency usd = Currency.getInstance("USD");

        assertThat(SampleHotels.all())
                .allSatisfy(hotel ->
                        assertThat(hotel.currency())
                                .isEqualTo(usd)
                );
    }

    @Test
    void shouldReturnUnmodifiableHotelList() {

        List<Hotel> hotels = SampleHotels.all();

        assertThatThrownBy(hotels::clear)
                .isInstanceOf(
                        UnsupportedOperationException.class
                );
    }
}
