package com.aniketproject.airlinereservation.Bookings;

import com.aniketproject.airlinereservation.Airlines.Airlines;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Bookings addBooking(Bookings bookings) {
        return bookingRepository.save(bookings);
    }

    public List<Bookings> getAllBookings() {
        return bookingRepository.findAll();
    }

    public boolean deleteBooking(Integer booking_ID)
    {
        if (!bookingRepository.existsById(booking_ID)) {
            return false;
        }
        bookingRepository.deleteById(booking_ID);
        return true;

    }




}
