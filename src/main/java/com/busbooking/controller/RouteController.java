package com.busbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.busbooking.entity.Route;
import com.busbooking.service.RouteService;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService service;

    // Add Route
    @PostMapping
    public Route addRoute(@RequestBody Route route) {
        return service.addRoute(route);
    }

    // Get All Routes
    @GetMapping
    public List<Route> getAllRoutes() {
        return service.getAllRoutes();
    }

    // Get Route By ID
    @GetMapping("/{id}")
    public Route getRouteById(@PathVariable Long id) {
        return service.getRouteById(id);
    }

    // Update Route
    @PutMapping("/{id}")
    public Route updateRoute(@PathVariable Long id, @RequestBody Route route) {
        return service.updateRoute(id, route);
    }

    // Delete Route
    @DeleteMapping("/{id}")
    public String deleteRoute(@PathVariable Long id) {
        service.deleteRoute(id);
        return "Route deleted successfully";
    }
}