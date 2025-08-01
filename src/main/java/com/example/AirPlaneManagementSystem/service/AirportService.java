package com.example.AirPlaneManagementSystem.service;

import com.example.AirPlaneManagementSystem.airplane.Airplane;
import com.example.AirPlaneManagementSystem.exception.AirplaneListEmpty;
import com.example.AirPlaneManagementSystem.exception.AirplaneNotFoundException;
import com.example.AirPlaneManagementSystem.exception.DeleteFlightException;
import com.example.AirPlaneManagementSystem.exception.EditAirplaneException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class AirportService {

    private static final Logger logger = LoggerFactory.getLogger(AirportService.class);
    ArrayList<Airplane> airplaneList = new ArrayList<>();



    public boolean createFlight(Airplane airplane) {
        boolean result = airplaneList.add(airplane);
        return result;
    }

    public ArrayList<Airplane> getAllFlights() {
        return airplaneList;
    }

    public Airplane findFlightById(int id) {
        for (Airplane airplane : airplaneList) {
            if(airplane.getId() == id){
                return airplane;
            }
        }
        logger.error("flight by this id is not found");
        throw new AirplaneNotFoundException("Flight with ID " + id + " not found");

    }

    public ArrayList<Airplane> findByCity(String city) {

        if (airplaneList.isEmpty()) {
            throw new AirplaneListEmpty("List is empty");
        }

        ArrayList<Airplane> airplaneCityList = new ArrayList<>();

        for(Airplane airplane : airplaneList){
            if(airplane.getCity().equals(city)){
                airplaneCityList.add(airplane);
            }
        }
        if(airplaneCityList.isEmpty()){
            throw new AirplaneListEmpty("List is empty");
        }
        return airplaneList;
    }

    public ArrayList<Airplane> findByCountry(String country) {

        if(airplaneList.isEmpty()){
            throw new AirplaneListEmpty("List is empty");
        }

        ArrayList<Airplane> airplanesCountryList = new ArrayList<>();

        for(Airplane airplane : airplaneList){
            if(airplane.getCountry().equals(country)){
                airplanesCountryList.add(airplane);
            }
        }
        if(airplanesCountryList.isEmpty()){
            throw new AirplaneListEmpty("List is empty");
        }
        return airplanesCountryList;
    }

    public String editFlight(Airplane editFlight) {
        for (Airplane airplane : airplaneList) {
            if (airplane.getId() == editFlight.getId()) {
                airplane.setTicketNumber(editFlight.getTicketNumber());
                airplane.setCity(editFlight.getCity());
                airplane.setCountry(editFlight.getCountry());
                airplane.setDepartureDate(editFlight.getDepartureDate());
                airplane.setArrivalDate(editFlight.getArrivalDate());
                return "Flight updated successfully";
            }
        }
        throw new EditAirplaneException("Flight with ID " + editFlight.getId() + " not found");
    }


    public String deleteFlight(int id) {
        for (Airplane airplane : airplaneList) {
            if (airplane.getId() == id) {
                airplaneList.remove(airplane);
                return "Flight deleted successfully";
            }
        }
        throw new DeleteFlightException("Flight with ID " + id + " not found");
    }

}


