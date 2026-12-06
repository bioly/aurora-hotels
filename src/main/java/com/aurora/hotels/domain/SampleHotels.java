
package com.aurora.hotels.domain;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

/**
 * Fictional hotel data used during the initial
 * development phases.
 *
 * A real application would obtain this information
 * from a database or external reservation system.
 */
public final class SampleHotels {

    private static final Currency USD =
            Currency.getInstance("USD");

    /**
     * Immutable collection of immutable Hotel objects.
     */
    private static final List<Hotel> HOTELS = List.of(

            new Hotel(
                    "H001",
                    "Aurora Bali",
                    "Indonesia",
                    "Ubud",
                    new BigDecimal("350.00"),
                    USD
            ),

            new Hotel(
                    "H002",
                    "Aurora Phuket",
                    "Thailand",
                    "Phuket",
                    new BigDecimal("280.00"),
                    USD
            ),

            new Hotel(
                    "H003",
                    "Aurora Bangkok",
                    "Thailand",
                    "Bangkok",
                    new BigDecimal("210.00"),
                    USD
            ),

            new Hotel(
                    "H004",
                    "Aurora Tokyo",
                    "Japan",
                    "Tokyo",
                    new BigDecimal("420.00"),
                    USD
            ),

            new Hotel(
                    "H005",
                    "Aurora Alps",
                    "Switzerland",
                    "Zermatt",
                    new BigDecimal("550.00"),
                    USD
            )
    );

    /**
     * Prevents instantiation of this utility class.
     */
    private SampleHotels() {
    }

    /**
     * Returns the immutable sample hotel catalogue.
     */
    public static List<Hotel> all() {
        return HOTELS;
    }
}
