package com.aniketproject.airlinereservation.Passenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PassengerService {
    @Autowired
    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    //Adding New Passengers Details in DataBase collection

    public Passenger addPassenger(Passenger passenger) {
        return passengerRepository.save(passenger);

    }

    //Fetching Passengers Details

    public List<Passenger> getPassenger()
    {
        return passengerRepository.findAll();
    }

    //Deleteing Passengers Details

    public boolean deletePassenger(String passengerEmailId)
    {
        if (!passengerRepository.existsById(passengerEmailId)) {
            return false;
        }
        passengerRepository.deleteById(passengerEmailId);
        return true;
    }

    // Updating Passenger Details


    public Passenger updatePassenger(String passengerEmailId, Passenger updatedPassenger) {

        Optional<Passenger> optionalExisting = passengerRepository.findById(passengerEmailId);

        if (optionalExisting.isEmpty()) {
            return null;
        }

        Passenger existing = optionalExisting.get();
        existing.setFirstName(updatedPassenger.getFirstName());
        existing.setLastName(updatedPassenger.getLastName());
        existing.setAddress(updatedPassenger.getAddress());
        existing.setPhoneNumber(updatedPassenger.getPhoneNumber());
        return passengerRepository.save(existing);
    }



}
