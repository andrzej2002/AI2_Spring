package com.example.lab_2.repository;

import com.example.lab_2.model.Location;
import com.example.lab_2.model.Measurement;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RepositoryRestResource(path = "measurements")
public interface MeasurementRepository extends JpaRepository<Measurement, Long> {
    Page<Measurement> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(pattern = "yyyy-MM-dd") @Param("date") LocalDate date,
            @Param("location") Location location,
            Pageable pageable
    );
}