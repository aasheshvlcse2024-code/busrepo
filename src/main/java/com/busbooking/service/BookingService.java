package com.busbooking.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.entity.Booking;
import com.busbooking.entity.Passenger;
import com.busbooking.entity.Schedule;
import com.busbooking.repository.BookingRepository;
import com.busbooking.repository.PassengerRepository;
import com.busbooking.repository.ScheduleRepository;

@Service
public class BookingService {

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    PassengerRepository passengerRepository;

    @Autowired
    ScheduleRepository scheduleRepository;

    // Add Booking
    public Booking addBooking(Booking booking) {

        Passenger passenger = passengerRepository
                .findById(booking.getPassenger().getId())
                .orElse(null);

        Schedule schedule = scheduleRepository
                .findById(booking.getSchedule().getId())
                .orElse(null);

        if (passenger == null || schedule == null) {
            return null;
        }

        booking.setPassenger(passenger);
        booking.setSchedule(schedule);

        booking.setTotalFare(
                schedule.getBus().getFare() * booking.getSeatsBooked()
        );

        booking.setBookingDate(LocalDateTime.now());

        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    // Get All Bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get Booking By ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    // Delete Booking
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}