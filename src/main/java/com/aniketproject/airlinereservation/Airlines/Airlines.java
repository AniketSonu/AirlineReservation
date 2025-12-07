package com.aniketproject.airlinereservation.Airlines;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;


@Document
public class Airlines {

    @Id
    private String id;
    private String CarrierName;
    private String OperatingDay;
    private String ArrivalTime;
    private String DepartureTime;
    private String SourceAirport;
    private String DestinationAirport;

    public Airlines() {

    }

    public Airlines(String id, String carrierName, String operatingDay, String arrivalTime, String departureTime, String sourceAirport, String destinationAirport) {
        this.id = id;
        CarrierName = carrierName;
        OperatingDay = operatingDay;
        ArrivalTime = arrivalTime;
        DepartureTime = departureTime;
        SourceAirport = sourceAirport;
        DestinationAirport = destinationAirport;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCarrierName() {
        return CarrierName;
    }

    public void setCarrierName(String carrierName) {
        CarrierName = carrierName;
    }

    public String getOperatingDay() {
        return OperatingDay;
    }

    public void setOperatingDay(String operatingDay) {
        OperatingDay = operatingDay;
    }

    public String getArrivalTime() {
        return ArrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        ArrivalTime = arrivalTime;
    }

    public String getDepartureTime() {
        return DepartureTime;
    }

    public void setDepartureTime(String departureTime) {
        DepartureTime = departureTime;
    }

    public String getSourceAirport() {
        return SourceAirport;
    }

    public void setSourceAirport(String sourceAirport) {
        SourceAirport = sourceAirport;
    }

    public String getDestinationAirport() {
        return DestinationAirport;
    }

    public void setDestinationAirport(String destinationAirport) {
        DestinationAirport = destinationAirport;
    }

    @Override
    public String toString() {
        return "Airlines{" +
                "id='" + id + '\'' +
                ", CarrierName='" + CarrierName + '\'' +
                ", OperatingDay='" + OperatingDay + '\'' +
                ", ArrivalTime='" + ArrivalTime + '\'' +
                ", DepartureTime='" + DepartureTime + '\'' +
                ", SourceAirport='" + SourceAirport + '\'' +
                ", DestinationAirport='" + DestinationAirport + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Airlines airlines = (Airlines) o;
        return Objects.equals(id, airlines.id) && Objects.equals(CarrierName, airlines.CarrierName) && Objects.equals(OperatingDay, airlines.OperatingDay) && Objects.equals(ArrivalTime, airlines.ArrivalTime) && Objects.equals(DepartureTime, airlines.DepartureTime) && Objects.equals(SourceAirport, airlines.SourceAirport) && Objects.equals(DestinationAirport, airlines.DestinationAirport);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, CarrierName, OperatingDay, ArrivalTime, DepartureTime, SourceAirport, DestinationAirport);
    }
}
