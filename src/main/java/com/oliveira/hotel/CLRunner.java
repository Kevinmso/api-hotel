package com.oliveira.hotel;

import com.oliveira.hotel.data.repository.ReservationRepository;
import com.oliveira.hotel.data.repository.RoomRepository;
import com.oliveira.hotel.model.RoomReservation;
import com.oliveira.hotel.service.RoomReservationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class CLRunner implements CommandLineRunner {
    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;
    private final RoomReservationService roomReservationService;

    public CLRunner(RoomRepository roomRepository, ReservationRepository reservationRepository,
                    RoomReservationService roomReservationService){
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
        this.roomReservationService = roomReservationService;
    }

    @Override
    public void run(String... args) throws Exception {
        List<RoomReservation> reservations = roomReservationService.getRoomReservationForDate(LocalDate.of(2023, 8, 28));
        reservations.forEach(System.out::println);
    }
}