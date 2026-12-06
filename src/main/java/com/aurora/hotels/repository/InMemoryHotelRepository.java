
package com.aurora.hotels.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.aurora.hotels.domain.Hotel;
import com.aurora.hotels.domain.SampleHotels;

/**
 * In-memory implementation of the hotel repository.
 *
 * Both the catalogue and its Hotel objects are immutable,
 * allowing safe concurrent read access.
 */
@Repository
public class InMemoryHotelRepository implements HotelRepository {

    private final List<Hotel> hotels = SampleHotels.all();

    /**
     * Returns the immutable hotel catalogue.
     *
     * No defensive copy is necessary because both the
     * collection and its elements are immutable.
     */
    @Override
    public List<Hotel> findAll() {
        return hotels;
    }

    /**
     * Searches the catalogue for a matching canonical ID.
     */
    @Override
    public Optional<Hotel> findById(String id) {

        return hotels.stream()
                .filter(hotel -> hotel.id().equals(id))
                .findFirst();
    }
}
