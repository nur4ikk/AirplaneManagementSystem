package com.example.AirPlaneManagementSystem.controller;

import com.example.AirPlaneManagementSystem.airplane.Airplane;
import com.example.AirPlaneManagementSystem.service.AirportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class AirportController {
    /**
     *
     * Создать контроллеры для следующих методов
     *
     * 1.createFlight
     * 2.getAllFlights
     * 3.findFlightById
     * 4.findByCity
     * 5.findByCountry
     * 6.editFlight
     * 7.deleteFlight
     *
     */

    @Autowired
    private AirportService airportService;


    @PostMapping("/create")
    public boolean createFlight(@RequestBody Airplane airport) {
        return airportService.createFlight(airport);
    }

    @GetMapping("/get")
    public List<Airplane> getAllFlights() {
        return airportService.getAllFlights();
    }

    @GetMapping("/find/{id}")
    public Airplane findFlightById(@PathVariable int id) {
        return airportService.findFlightById(id);
    }

    @GetMapping("/findCity/{city}")
    public ArrayList<Airplane> findByCity(@PathVariable String city) {
        return airportService.findByCity(city);
    }

    @GetMapping("/findCountry/{country}")
    public ArrayList<Airplane> findByCountry(@PathVariable String country) {
        return airportService.findByCountry(country);
    }

    @PutMapping("/edit")
    public String editFlight(@RequestBody Airplane airplane) {
        return airportService.editFlight(airplane);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteFlight(@PathVariable int id) {
        return airportService.deleteFlight(id);
    }



}


