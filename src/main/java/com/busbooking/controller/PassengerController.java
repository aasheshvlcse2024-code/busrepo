package com.busbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.busbooking.entity.Passenger;
import com.busbooking.service.PassengerService;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    @Autowired
    PassengerService service;

    // Add Passenger
    @PostMapping
    public Passenger addPassenger(@RequestBody Passenger passenger) {
        return service.addPassenger(passenger);
    }

    // Get All Passengers
    @GetMapping
    public List<Passenger> getAllPassengers() {
        return service.getAllPassengers();
    }

    // Get Passenger By ID
    @GetMapping("/{id}")
    public Passenger getPassengerById(@PathVariable Long id) {
        return service.getPassengerById(id);
    }

    // Update Passenger
    @PutMapping("/{id}")
    public Passenger updatePassenger(@PathVariable Long id,
                                     @RequestBody Passenger passenger) {
        return service.updatePassenger(id, passenger);
    }

    // Delete Passenger
    @DeleteMapping("/{id}")
    public String deletePassenger(@PathVariable Long id) {
        service.deletePassenger(id);
        return "Passenger deleted successfully";
    }
}