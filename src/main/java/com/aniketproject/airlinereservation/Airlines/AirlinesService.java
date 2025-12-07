package com.aniketproject.airlinereservation.Airlines;

import com.aniketproject.airlinereservation.Passenger.Passenger;
import org.springframework.stereotype.Service;

@Service
public class AirlinesService {

    private final AirlinesRepository airlinesRepository;

    public AirlinesService(AirlinesRepository airlinesRepository) {
        this.airlinesRepository = airlinesRepository;

    }

    //Adding New Airlines Details in DataBase collection

    public Airlines addAirlines(Airlines airlines) {
        return airlinesRepository.save(airlines);

    }






}
