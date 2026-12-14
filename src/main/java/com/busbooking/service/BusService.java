package com.busbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.entity.Bus;
import com.busbooking.repository.BusRepository;

@Service
public class BusService {

    @Autowired
    private BusRepository repository;

    // Add Bus
    public Bus addBus(Bus bus) {
        return repository.save(bus);
    }

    // Get All Buses
    public List<Bus> getAllBuses() {
        return repository.findAll();
    }

    // Get Bus By ID
    public Bus getBusById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Bus
    public Bus updateBus(Long id, Bus newBus) {

        Bus bus = repository.findById(id).orElse(null);

        if (bus != null) {

            bus.setBusName(newBus.getBusName());
            bus.setSource(newBus.getSource());
            bus.setDestination(newBus.getDestination());
            bus.setTotalSeats(newBus.getTotalSeats());
            bus.setAvailableSeats(newBus.getAvailableSeats());
            bus.setFare(newBus.getFare());

            return repository.save(bus);
        }

        return null;
    }

    // Delete Bus
    public void deleteBus(Long id) {
        repository.deleteById(id);
    }
}