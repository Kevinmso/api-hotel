package com.oliveira.hotel.service;

import com.oliveira.hotel.data.entity.Guest;
import com.oliveira.hotel.data.entity.Reservation;
import com.oliveira.hotel.data.entity.Room;
import com.oliveira.hotel.data.repository.GuestRepository;
import com.oliveira.hotel.data.repository.ReservationRepository;
import com.oliveira.hotel.data.repository.RoomRepository;
import com.oliveira.hotel.model.RoomReservation;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class RoomReservationService {
    private RoomRepository roomRepository;
    private GuestRepository guestRepository;
    private ReservationRepository reservationRepository;

    public RoomReservationService(RoomRepository roomRepository, GuestRepository guestRepository,
                                  ReservationRepository reservationRepository) {
        this.roomRepository = roomRepository;
        this.guestRepository = guestRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<RoomReservation> getRoomReservationForDate(LocalDate reservationDate){
        Map<Long, RoomReservation> roomReservations = new HashMap<>();
        List<Room> rooms = roomRepository.findAll();
        rooms.forEach(room -> {
            RoomReservation rr = new RoomReservation();
            rr.setRoomId(room.getId());
            rr.setRoomName(room.getName());
            rr.setRoomNumber(room.getRoomNumber());
            roomReservations.put(rr.getRoomId(), rr);
        });

        List<Reservation> reservations = reservationRepository.findAllByResDate(reservationDate);
        reservations.forEach(reservation -> {
            RoomReservation rr = roomReservations.get(reservation.getRoomId());
            rr.setReservationId(reservation.getReservationId());
            rr.setReservationDate(reservation.getResDate());

            Optional<Guest> guest = guestRepository.findById(reservation.getGuestId());
            rr.setGuestId(guest.get().getGuestId());
            rr.setFirstName(guest.get().getFirstName());
            rr.setLastName(guest.get().getLastName());
        });
        return roomReservations.values().stream().toList();
    }
}