
package com.aniketproject.airlinereservation.Bookings;

import com.aniketproject.airlinereservation.Passenger.Passenger;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

@Document
public class Bookings {

    @Id
    private Integer BookingId;
    private String TravelDate;
    private String TotalPrice;
    private String BookingStatus;


    public Bookings(){

    }

    public Bookings(Integer BookingId, String TravelDate, String TotalPrice, String BookingStatus) {
        this.BookingId = BookingId;
        this.TravelDate = TravelDate;
        this.TotalPrice = TotalPrice;
        this.BookingStatus = BookingStatus;

    }



    public Integer getBookingId() {
        return BookingId;
    }

    public void setBookingId(Integer bookingId) {
        BookingId = bookingId;
    }

    public String getTravelDate() {
        return TravelDate;
    }

    public void setTravelDate(String travelDate) {
        TravelDate = travelDate;
    }

    public String getTotalPrice() {
        return TotalPrice;
    }

    public void setTotalPrice(String totalPrice) {
        TotalPrice = totalPrice;
    }

    public String getBookingStatus() {
        return BookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        BookingStatus = bookingStatus;
    }

    @Override
    public String toString() {
        return "Bookings{" +
                "BookingId=" + BookingId +
                ", TravelDate='" + TravelDate + '\'' +
                ", TotalPrice='" + TotalPrice + '\'' +
                ", BookingStatus='" + BookingStatus + '\'' +

                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bookings bookings = (Bookings) o;
        return Objects.equals(BookingId, bookings.BookingId) && Objects.equals(TravelDate, bookings.TravelDate) && Objects.equals(TotalPrice, bookings.TotalPrice) && Objects.equals(BookingStatus, bookings.BookingStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(BookingId, TravelDate, TotalPrice, BookingStatus);
    }
}
