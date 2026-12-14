package com.busbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busbooking.entity.Schedule;
import com.busbooking.repository.ScheduleRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ScheduleService {

    @Autowired
    ScheduleRepository repository;

    // Add Schedule
    public Schedule addSchedule(Schedule schedule) {
        return repository.save(schedule);
    }

    // Get All Schedules
    public List<Schedule> getAllSchedules() {
        return repository.findAll();
    }

    // Get Schedule By ID
    public Schedule getScheduleById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Schedule
    public Schedule updateSchedule(Long id, Schedule newSchedule) {

        Schedule oldSchedule = repository.findById(id).orElse(null);

        if (oldSchedule != null) {

            oldSchedule.setBus(newSchedule.getBus());
            oldSchedule.setRoute(newSchedule.getRoute());
            oldSchedule.setDepartureDateTime(newSchedule.getDepartureDateTime());
            oldSchedule.setArrivalDateTime(newSchedule.getArrivalDateTime());

            return repository.save(oldSchedule);
        }

        return null;
    }

    // Delete Schedule
    public void deleteSchedule(Long id) {
        repository.deleteById(id);
    }
 // Search Buses
    public List<Schedule> searchBuses(String source, String destination, LocalDate journeyDate) {

        LocalDateTime startDate = journeyDate.atStartOfDay();

        LocalDateTime endDate = journeyDate.atTime(23, 59, 59);

        return repository.findByRoute_SourceIgnoreCaseAndRoute_DestinationIgnoreCaseAndDepartureDateTimeBetween(
                source,
                destination,
                startDate,
                endDate
        );
    }
}