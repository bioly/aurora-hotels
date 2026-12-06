
package com.aurora.hotels.repository;

import java.util.List;
import java.util.Optional;

import com.aurora.hotels.domain.Hotel;

/**
 * Defines the contract for accessing hotel data.
 *
 * The caller does not need to know whether the data
 * comes from memory, a database or an external API.
 */
public interface HotelRepository {

    /**
     * Returns all available hotel catalogue entries.
     *
     * Returns an empty list if no hotels exist.
     * Never returns null.
     */
    List<Hotel> findAll();

    /**
     * Finds a hotel by its unique, canonical ID.
     *
     * Returns Optional.empty() if the hotel does not exist.
     * The caller is responsible for normalizing the ID.
     */
    Optional<Hotel> findById(String id);
}
