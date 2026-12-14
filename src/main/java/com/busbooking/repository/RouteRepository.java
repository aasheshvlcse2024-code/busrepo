package com.busbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.entity.Route;

public interface RouteRepository extends JpaRepository<Route, Long> {

}