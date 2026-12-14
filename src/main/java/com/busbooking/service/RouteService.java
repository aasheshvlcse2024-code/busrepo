package com.busbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.entity.Route;
import com.busbooking.repository.RouteRepository;

@Service
public class RouteService {

    @Autowired
    private RouteRepository repository;

    // Add Route
    public Route addRoute(Route route) {
        return repository.save(route);
    }

    // Get All Routes
    public List<Route> getAllRoutes() {
        return repository.findAll();
    }

    // Get Route By ID
    public Route getRouteById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Route
    public Route updateRoute(Long id, Route newRoute) {

        Route route = repository.findById(id).orElse(null);

        if (route != null) {

            route.setSource(newRoute.getSource());
            route.setDestination(newRoute.getDestination());
            route.setDistance(newRoute.getDistance());

            return repository.save(route);
        }

        return null;
    }

    // Delete Route
    public void deleteRoute(Long id) {
        repository.deleteById(id);
    }
}