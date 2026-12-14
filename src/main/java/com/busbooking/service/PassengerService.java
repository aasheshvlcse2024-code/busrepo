package com.busbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.entity.Passenger;
import com.busbooking.repository.PassengerRepository;

@Service
public class PassengerService {

    @Autowired
    PassengerRepository repository;

    // Add Passenger
    public Passenger addPassenger(Passenger passenger) {
        return repository.save(passenger);
    }

    // Get All Passengers
    public List<Passenger> getAllPassengers() {
        return repository.findAll();
    }

    // Get Passenger By ID
    public Passenger getPassengerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Passenger
    public Passenger updatePassenger(Long id, Passenger newPassenger) {

        Passenger oldPassenger = repository.findById(id).orElse(null);

        if (oldPassenger != null) {

            oldPassenger.setName(newPassenger.getName());
            oldPassenger.setEmail(newPassenger.getEmail());
            oldPassenger.setPhone(newPassenger.getPhone());

            return repository.save(oldPassenger);
        }

        return null;
    }

    // Delete Passenger
    public void deletePassenger(Long id) {
        repository.deleteById(id);
    }
}