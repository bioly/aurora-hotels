
package com.aurora.hotels.service;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.aurora.hotels.domain.Hotel;
import com.aurora.hotels.domain.SampleHotels;
import com.aurora.hotels.repository.HotelRepository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

/**
 * Unit tests for hotel discovery business logic.
 *
 * The repository is mocked, so these tests do not
 * depend on Spring or a real persistence implementation.
 */
@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository repository;

    private HotelService service;

    private final List<Hotel> hotels = SampleHotels.all();

    @BeforeEach
    void setUp() {

        // Explicit constructor injection.
        service = new HotelService(repository);
    }

    @Test
    void shouldReturnAllHotels() {

        // Arrange: configure the mock repository.
        when(repository.findAll()).thenReturn(hotels);

        // Act: execute business logic.
        List<Hotel> result = service.findAll();

        // Assert: verify the returned data.
        assertThat(result).containsExactlyElementsOf(hotels);

        // Verify collaboration with the repository.
        verify(repository).findAll();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Thailand",
            "thailand",
            "THAILAND",
            " Thailand ",
            "Thai"
    })
    void shouldSearchHotelsByCountry(String destination) {

        when(repository.findAll()).thenReturn(hotels);

        List<Hotel> result = service.search(destination);

        assertThat(result)
                .extracting(Hotel::id)
                .containsExactlyInAnyOrder("H002", "H003");
    }

    @Test
    void shouldSearchHotelsByCity() {

        when(repository.findAll()).thenReturn(hotels);

        List<Hotel> result = service.search("Phuket");

        assertThat(result)
                .extracting(Hotel::id)
                .containsExactly("H002");
    }

    @Test
    void shouldReturnEmptyListForUnknownDestination() {

        when(repository.findAll()).thenReturn(hotels);

        List<Hotel> result = service.search("Australia");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldReturnAllHotelsForBlankDestination(
            String destination
    ) {

        when(repository.findAll()).thenReturn(hotels);

        List<Hotel> result = service.search(destination);

        assertThat(result).containsExactlyElementsOf(hotels);
    }

    @Test
    void shouldHandleEmptyRepository() {

        when(repository.findAll()).thenReturn(List.of());

        List<Hotel> result = service.search("Thailand");

        assertThat(result).isEmpty();
    }

    @Test
    void shouldFindHotelById() {

        Hotel expectedHotel = hotels.getFirst();

        when(repository.findById("H001"))
                .thenReturn(Optional.of(expectedHotel));

        Optional<Hotel> result = service.findById("H001");

        assertThat(result).contains(expectedHotel);

        verify(repository).findById("H001");
    }

    @ParameterizedTest
    @ValueSource(strings = {"h001", " H001 ", " h001 "})
    void shouldNormalizeHotelId(String input) {

        Hotel expectedHotel = hotels.getFirst();

        when(repository.findById("H001"))
                .thenReturn(Optional.of(expectedHotel));

        Optional<Hotel> result = service.findById(input);

        assertThat(result).contains(expectedHotel);

        verify(repository).findById("H001");
    }

    @Test
    void shouldReturnEmptyOptionalForUnknownHotel() {

        when(repository.findById("H999"))
                .thenReturn(Optional.empty());

        Optional<Hotel> result = service.findById("H999");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   "})
    void shouldRejectInvalidHotelId(String invalidId) {

        assertThatThrownBy(() -> service.findById(invalidId))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Hotel ID must not be blank");

        // Invalid input must be rejected before
        // communicating with the repository.
        verifyNoInteractions(repository);
    }

    @Test
    void shouldRejectNullRepository() {

        assertThatThrownBy(() -> new HotelService(null))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("Hotel repository must not be null");
    }
}
