package com.aniketproject.airlinereservation.Airlines;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

@Document
public class Airlines {
    @Id
    private String id;
    private String airlineName;
    private String airlineCode;
    private String source_airport;
    private String destination_airport;
    private String timings;

    public Airlines()
    {
    }

    public Airlines(String id, String airlineName, String airlineCode, String source_airport, String destination_airport, String timings) {
        this.id = id;
        this.airlineName = airlineName;
        this.airlineCode = airlineCode;
        this.source_airport = source_airport;
        this.destination_airport = destination_airport;
        this.timings = timings;
    }

    public String getId() {
        return id;
    }


    public void setId(String id) {
        this.id = id;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public void setAirlineCode(String airlineCode) {
        this.airlineCode = airlineCode;
    }

    public String getSource_airport() {
        return source_airport;
    }

    public void setSource_airport(String source_airport) {
        this.source_airport = source_airport;
    }

    public String getTimings() {
        return timings;
    }

    public void setTimings(String timings) {
        this.timings = timings;
    }

    public String getDestination_airport() {
        return destination_airport;
    }

    public void setDestination_airport(String destination_airport) {
        this.destination_airport = destination_airport;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Airlines airlines = (Airlines) o;
        return Objects.equals(id, airlines.id) && Objects.equals(airlineName, airlines.airlineName) && Objects.equals(airlineCode, airlines.airlineCode) && Objects.equals(source_airport, airlines.source_airport) && Objects.equals(destination_airport, airlines.destination_airport) && Objects.equals(timings, airlines.timings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, airlineName, airlineCode, source_airport, destination_airport, timings);
    }
}
