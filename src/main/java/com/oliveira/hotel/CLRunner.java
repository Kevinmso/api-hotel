package com.oliveira.hotel;

import com.oliveira.hotel.data.entity.Reservation;
import com.oliveira.hotel.data.entity.Room;
import com.oliveira.hotel.data.repository.ReservationRepository;
import com.oliveira.hotel.data.repository.RoomRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class CLRunner implements CommandLineRunner {
    private final RoomRepository roomRepository;
    private final ReservationRepository reservationRepository;

    public CLRunner(RoomRepository roomRepository, ReservationRepository reservationRepository){
        this.roomRepository = roomRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        List<Room> rooms = roomRepository.findAll();
        Optional<Room> room = roomRepository.findByRoomNumberIgnoreCase("V2");
        System.out.println(room);
        for(Room r : rooms){
            System.out.println(r);
        }

        List<Reservation> reservations = reservationRepository.findAllByResDate(LocalDate.of(2023, 8, 28));
        for(Reservation re : reservations){
            System.out.println(re);
        }
    }
}