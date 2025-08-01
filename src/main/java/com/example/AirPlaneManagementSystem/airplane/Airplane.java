package com.example.AirPlaneManagementSystem.airplane;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Objects;


@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Airplane {
    private int id;
    private String ticketNumber;
    private String airportName;
    private LocalDate arrivalDate;
    private LocalDate departureDate;
    private String city;
    private String Country;



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        this.airportName = airportName;
    }

    public LocalDate getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(LocalDate arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Airplane airplane = (Airplane) o;
        return id == airplane.id && Objects.equals(ticketNumber,
                airplane.ticketNumber) && Objects.equals(airportName, airplane.airportName)
                && Objects.equals(arrivalDate, airplane.arrivalDate)
                && Objects.equals(departureDate, airplane.departureDate)
                && Objects.equals(city, airplane.city) && Objects.equals(Country, airplane.Country);
    }

    @Override
    public int hashCode() {
        int result = id;
        result = 31 * result + Objects.hashCode(ticketNumber);
        result = 31 * result + Objects.hashCode(airportName);
        result = 31 * result + Objects.hashCode(arrivalDate);
        result = 31 * result + Objects.hashCode(departureDate);
        result = 31 * result + Objects.hashCode(city);
        result = 31 * result + Objects.hashCode(Country);
        return result;
    }
}
