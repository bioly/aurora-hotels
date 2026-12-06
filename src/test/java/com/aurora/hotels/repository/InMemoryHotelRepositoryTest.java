
package com.aurora.hotels.repository;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.aurora.hotels.domain.Hotel;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Unit tests for the in-memory repository.
 *
 * Spring is not required because the repository
 * can be instantiated as an ordinary Java object.
 */
class InMemoryHotelRepositoryTest {

    private HotelRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryHotelRepository();
    }

    @Test
    void shouldReturnAllHotels() {

        List<Hotel> hotels = repository.findAll();

        assertThat(hotels).hasSize(5);

        assertThat(hotels)
                .extracting(Hotel::id)
                .containsExactlyInAnyOrder(
                        "H001",
                        "H002",
                        "H003",
                        "H004",
                        "H005"
                );
    }

    @Test
    void shouldFindHotelById() {

        Optional<Hotel> result =
                repository.findById("H001");

        assertThat(result).isPresent();

        assertThat(result.orElseThrow().name())
                .isEqualTo("Aurora Bali");
    }

    @Test
    void shouldReturnEmptyOptionalForUnknownHotel() {

        Optional<Hotel> result =
                repository.findById("H999");

        assertThat(result).isEmpty();
    }

    @Test
    void shouldReturnUnmodifiableCatalogue() {

        List<Hotel> hotels = repository.findAll();

        assertThatThrownBy(hotels::clear)
                .isInstanceOf(
                        UnsupportedOperationException.class
                );
    }
}
