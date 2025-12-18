package com.aniketproject.airlinereservation.Airlines;

import com.aniketproject.airlinereservation.Passenger.Passenger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AirlinesService {

    @Autowired
    private final AirlinesRepository airlinesRepository;

    public AirlinesService(AirlinesRepository airlinesRepository) {
        this.airlinesRepository = airlinesRepository;
    }

    public Airlines addAirlines(Airlines airlines) {
        return airlinesRepository.save(airlines);
    }

    public List<Airlines> getAllAirlines()
    {
        return airlinesRepository.findAll();
    }




    public List<Airlines> getAllAirlinesByDate(Date date)
    {
        return airlinesRepository.findAirlinesByDate(date);
    }


    public boolean deleteairline(String airline_ID)
    {
        if (!airlinesRepository.existsById(airline_ID)) {
            return false;
        }
        airlinesRepository.deleteById(airline_ID);
        return true;
    }

    public Airlines updateAirline(String airline_ID, Airlines updatedAirline) {

        Optional<Airlines> optionalExisting = airlinesRepository.findById(airline_ID);

        if (optionalExisting.isEmpty()) {
            return null;
        }

        Airlines existing = optionalExisting.get();
        existing.setAirlineName(updatedAirline.getAirlineName());
        existing.setAirlineCode(updatedAirline.getAirlineCode());
        existing.setDestination_airport(updatedAirline.getDestination_airport());
        existing.setSource_airport(updatedAirline.getSource_airport());
        existing.setTimings(updatedAirline.getTimings());
        return airlinesRepository.save(existing);
    }


}
