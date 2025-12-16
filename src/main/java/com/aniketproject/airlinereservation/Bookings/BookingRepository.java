
package com.aniketproject.airlinereservation.Bookings;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookingRepository extends MongoRepository<Bookings, Integer> {
}
