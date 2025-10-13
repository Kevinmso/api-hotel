package com.oliveira.hotel.data.repository;

import com.oliveira.hotel.data.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findAllByResDate(LocalDate resDate);
}