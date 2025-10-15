package com.oliveira.hotel.web.api;

import com.oliveira.hotel.data.entity.Reservation;
import com.oliveira.hotel.data.repository.ReservationRepository;
import com.oliveira.hotel.web.exception.NotFoundException;
import io.micrometer.common.util.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reservations")
public class ReservationApiController {
    private final ReservationRepository reservationRepository;

    public ReservationApiController(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @GetMapping
    public List<Reservation> getAllReservations(@RequestParam(value = "date", required = false) String dateString) {
        if (StringUtils.isNotBlank(dateString)) {
            // Converte a String para LocalDate usando o formato padrão (yyyy-MM-dd)
            LocalDate date = LocalDate.parse(dateString);
            return this.reservationRepository.findAllByResDate(date);
        }
        return this.reservationRepository.findAll();
    }



    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation createReservation(@RequestBody Reservation reservation){
        return reservationRepository.save(reservation);
    }

    @GetMapping("/{id}")
    public Reservation getReservation(@PathVariable("id") long id){
        Optional<Reservation> reservation = reservationRepository.findById(id);
        if(reservation.isEmpty()){
            throw new NotFoundException("reservation not found with id:" + id);
        }
        return reservation.get();
    }

    @PutMapping("/{id}")
    public Reservation updateReservation(@PathVariable("id") long id, @RequestBody Reservation reservation){
        if(id != reservation.getReservationId()){
            throw new NotFoundException("id on path doesn't match body");
        }
        return reservationRepository.save(reservation);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.RESET_CONTENT)
    public void deleteReservation(@PathVariable("id") long id){
        reservationRepository.deleteById(id);
    }
}
