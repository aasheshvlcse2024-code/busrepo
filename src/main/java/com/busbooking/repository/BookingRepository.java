package com.busbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

}