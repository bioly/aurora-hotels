
package com.aurora.hotels.service;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aurora.hotels.domain.Hotel;
import com.aurora.hotels.repository.HotelRepository;

/**
 * Provides hotel discovery business operations.
 *
 * The service depends on the repository abstraction,
 * not on a specific persistence implementation.
 *
 * It is shared by future REST and MCP adapters.
 */
@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    /**
     * Constructor-based dependency injection.
     *
     * Spring automatically provides an implementation
     * of HotelRepository.
     */
    public HotelService(HotelRepository hotelRepository) {

        this.hotelRepository = Objects.requireNonNull(
                hotelRepository,
                "Hotel repository must not be null"
        );
    }

    /**
     * Returns the complete hotel catalogue.
     */
    public List<Hotel> findAll() {
        return hotelRepository.findAll();
    }

    /**
     * Searches hotels by country or city.
     *
     * Search is case-insensitive and supports
     * partial matches.
     *
     * A null or blank destination returns all hotels.
     */
    public List<Hotel> search(String destination) {

        if (destination == null || destination.isBlank()) {
            return findAll();
        }

        String query = normalize(destination);

        return hotelRepository.findAll()
                .stream()
                .filter(hotel ->
                        normalize(hotel.country()).contains(query)
                        || normalize(hotel.city()).contains(query)
                )
                .toList();
    }

    /**
     * Finds a hotel by its unique ID.
     *
     * IDs are normalized to uppercase.
     * Unknown IDs return Optional.empty().
     */
    public Optional<Hotel> findById(String id) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                    "Hotel ID must not be blank"
            );
        }

        String normalizedId = id.strip()
                .toUpperCase(Locale.ROOT);

        return hotelRepository.findById(normalizedId);
    }

    /**
     * Normalizes text for locale-independent searching.
     */
    private static String normalize(String value) {

        return value.strip()
                .toLowerCase(Locale.ROOT);
    }
}
