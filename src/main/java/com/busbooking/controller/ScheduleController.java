package com.busbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.busbooking.entity.Schedule;
import com.busbooking.service.ScheduleService;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    @Autowired
    ScheduleService service;

    // Add Schedule
    @PostMapping
    public Schedule addSchedule(@RequestBody Schedule schedule) {
        return service.addSchedule(schedule);
    }

    // Get All Schedules
    @GetMapping
    public List<Schedule> getAllSchedules() {
        return service.getAllSchedules();
    }

    // Get Schedule By ID
    @GetMapping("/{id}")
    public Schedule getScheduleById(@PathVariable Long id) {
        return service.getScheduleById(id);
    }

    // Update Schedule
    @PutMapping("/{id}")
    public Schedule updateSchedule(@PathVariable Long id,
                                   @RequestBody Schedule schedule) {
        return service.updateSchedule(id, schedule);
    }

    // Delete Schedule
    @DeleteMapping("/{id}")
    public String deleteSchedule(@PathVariable Long id) {
        service.deleteSchedule(id);
        return "Schedule deleted successfully";
    }
 // Search Buses
    @GetMapping("/search")
    public List<Schedule> searchBuses(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate journeyDate) {

        return service.searchBuses(source, destination, journeyDate);
    }
}