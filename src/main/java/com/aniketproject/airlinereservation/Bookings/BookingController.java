package com.aniketproject.airlinereservation.Bookings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/addbooking")
    public ResponseEntity<String> addBooking(@RequestBody Bookings bookings) {
        Bookings saved = bookingService.addBooking(bookings);
        return ResponseEntity.status(HttpStatus.CREATED).body("Passenger Document created with Email_id: " + saved.getBookingId());

    }

    @GetMapping("/getbooking")
    public ResponseEntity<List<Bookings>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @DeleteMapping("/deletebooking/{booking_ID}")
    public ResponseEntity<String> deleteBooking(@PathVariable Integer booking_ID) {

        boolean deleted = bookingService.deleteBooking(booking_ID);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Booking with Booking_ID " + booking_ID + " not found.");
        }

        return ResponseEntity.ok("Booking with Booking_ID " + booking_ID + " deleted successfully.");
    }


}
