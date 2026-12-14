package com.busbooking.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    List<Schedule> findByRoute_SourceIgnoreCaseAndRoute_DestinationIgnoreCaseAndDepartureDateTimeBetween(
            String source,
            String destination,
            LocalDateTime startDate,
            LocalDateTime endDate
    );

}