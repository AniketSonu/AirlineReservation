package com.aniketproject.airlinereservation.Airlines;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Date;
import java.util.List;


public interface AirlinesRepository extends MongoRepository<Airlines, String> {

    List<Airlines> findAirlinesByDate(Date date);



}
