package com.aniketproject.airlinereservation.Passenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/passenger")
public class PassengerController {

    @Autowired
    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @PostMapping("/addpassenger")
    public ResponseEntity<String> addPassenger(@RequestBody Passenger passenger) {
        Passenger saved = passengerService.addPassenger(passenger);
        return ResponseEntity.status(HttpStatus.CREATED).body("Passenger Document created with Email_id: " + saved.getEmail());

    }

    @GetMapping("getpassenger")
    public ResponseEntity<List<Passenger>> getPassenger() {
        return ResponseEntity.ok(passengerService.getPassenger());

    }

    @DeleteMapping("deletepassenger/{passengerEmailId}")
    public ResponseEntity<String> deletePassenger(@PathVariable String passengerEmailId) {

        boolean deleted = passengerService.deletePassenger(passengerEmailId);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Passenger with Email_ID " + passengerEmailId + " not found.");
        }

        return ResponseEntity.ok("Passenger with Email_ID " + passengerEmailId + " deleted successfully.");
    }
    @DeleteMapping("deletepassenger")
    public ResponseEntity<String> deleteAllPassenger(@RequestBody Map<String, String> passengerEmailId ) {


        boolean deleted = passengerService.deletePassenger(passengerEmailId.toString());

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Passenger with Email_ID " + passengerEmailId + " not found.");
        }

        return ResponseEntity.ok("Passenger with ID " + passengerEmailId + " deleted successfully.");

    }

    @PutMapping("/updatePassenger/{passengerEmailId}")
    public ResponseEntity<String> updatePassenger(@PathVariable String passengerEmailId, @RequestBody Passenger updatePassenger) {

        Passenger updated = passengerService.updatePassenger(passengerEmailId, updatePassenger);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Passenger with ID " + passengerEmailId + " not found.");
        }

        return ResponseEntity.ok("Passenger with ID " + passengerEmailId + " updated successfully.");
    }






}
