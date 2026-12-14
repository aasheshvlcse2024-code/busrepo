package com.busbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {

}