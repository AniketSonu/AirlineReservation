package com.aniketproject.airlinereservation.Airlines;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.Objects;

@Document
public class Airlines {
    @Id
    private String airline_id;
    private String airlineName;
    private String airlineCode;
    private String source_airport;
    private String destination_airport;
    private String timings;
    private Date date;
    private String total_seats;
    private String available_seats;

    public Airlines()
    {
    }


    public Airlines(String available_seats, String total_seats, Date date, String timings, String destination_airport, String source_airport, String airlineCode, String airlineName, String airline_id) {
        this.available_seats = available_seats;
        this.total_seats = total_seats;
        this.date = date;
        this.timings = timings;
        this.destination_airport = destination_airport;
        this.source_airport = source_airport;
        this.airlineCode = airlineCode;
        this.airlineName = airlineName;
        this.airline_id = airline_id;
    }

    @Override
    public String toString() {
        return "Airlines{" +
                "airline_id='" + airline_id + '\'' +
                ", airlineName='" + airlineName + '\'' +
                ", airlineCode='" + airlineCode + '\'' +
                ", source_airport='" + source_airport + '\'' +
                ", destination_airport='" + destination_airport + '\'' +
                ", timings='" + timings + '\'' +
                ", date=" + date +
                ", total_seats='" + total_seats + '\'' +
                ", available_seats='" + available_seats + '\'' +
                '}';
    }

    public String getAirline_id() {
        return airline_id;
    }


    public void setAirline_id(String airline_id) {
        this.airline_id = airline_id;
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

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTotal_seats() {
        return total_seats;
    }

    public void setTotal_seats(String total_seats) {
        this.total_seats = total_seats;
    }

    public String getAvailable_seats() {
        return available_seats;
    }

    public void setAvailable_seats(String available_seats) {
        this.available_seats = available_seats;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Airlines airlines = (Airlines) o;
        return Objects.equals(airline_id, airlines.airline_id) && Objects.equals(airlineName, airlines.airlineName) && Objects.equals(airlineCode, airlines.airlineCode) && Objects.equals(source_airport, airlines.source_airport) && Objects.equals(destination_airport, airlines.destination_airport) && Objects.equals(timings, airlines.timings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(airline_id, airlineName, airlineCode, source_airport, destination_airport, timings);
    }
}
