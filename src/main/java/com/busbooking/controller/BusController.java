package com.busbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.busbooking.entity.Bus;
import com.busbooking.service.BusService;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    @Autowired
    private BusService service;

    // Add Bus
    @PostMapping
    public Bus addBus(@RequestBody Bus bus) {
        return service.addBus(bus);
    }

    // Get All Buses
    @GetMapping
    public List<Bus> getAllBuses() {
        return service.getAllBuses();
    }

    // Get Bus By ID
    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable Long id) {
        return service.getBusById(id);
    }

    // Update Bus
    @PutMapping("/{id}")
    public Bus updateBus(@PathVariable Long id, @RequestBody Bus bus) {
        return service.updateBus(id, bus);
    }

    // Delete Bus
    @DeleteMapping("/{id}")
    public String deleteBus(@PathVariable Long id) {
        service.deleteBus(id);
        return "Bus deleted successfully";
    }
}