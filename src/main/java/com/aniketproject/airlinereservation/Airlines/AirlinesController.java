package com.aniketproject.airlinereservation.Airlines;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/airlines")
public class AirlinesController {
    @Autowired
    private final AirlinesService airlinesService;

    public AirlinesController(AirlinesService airlinesService) {
        this.airlinesService = airlinesService;

    }

    @PostMapping("/addairlines")
    public ResponseEntity<String> addAirlines(@RequestBody Airlines airlines) {
        Airlines saved = airlinesService.addAirlines(airlines);
        return ResponseEntity.status(HttpStatus.CREATED).body("Airlines Document created with Email_id: " + saved.getAirline_id());
    }


    @GetMapping("/getairline")
    public ResponseEntity<List<Airlines>> getAllAirlines() {
        return ResponseEntity.ok(airlinesService.getAllAirlines());
    }

    @GetMapping("/SearchAirline/{Date}")
    public ResponseEntity<List<Airlines>> SearchAirline(@PathVariable Date date) {
        return ResponseEntity.ok(airlinesService.getAllAirlinesByDate(date != null ? date : new Date()));
    }

    @DeleteMapping("/deleteairlines/{airline_ID}")
    public ResponseEntity<String> deleteairline(@PathVariable String airline_ID) {

        boolean deleted = airlinesService.deleteairline(airline_ID);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Airline with Airline_ID " + airline_ID + " not found.");
        }

        return ResponseEntity.ok("Airline with Airline_ID " + airline_ID + " deleted successfully.");
    }


    @PutMapping("/updateairline/{airline_ID}")
    public ResponseEntity<String> updateAirline(@PathVariable String airline_ID, @RequestBody Airlines updateAirline) {

        Airlines updated = airlinesService.updateAirline(airline_ID, updateAirline);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Airline with ID " + airline_ID + " not found.");
        }

        return ResponseEntity.ok("Airline with ID " + airline_ID + " updated successfully.");
    }


}
