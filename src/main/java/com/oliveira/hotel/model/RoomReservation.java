package com.oliveira.hotel.model;

import lombok.Data;

import java.time.LocalDate;

/* Reúne atributos de Guest, Room e Reservation */
@Data
public class RoomReservation {
    private long roomId;
    private String roomName;
    private String roomNumber;
    private long reservationId;
    private long guestId;
    private LocalDate reservationDate;
    private String firstName;
    private String lastName;

    public String getGuestName() {
        String f = (firstName != null && !firstName.isBlank()) ? firstName : "";
        String l = (lastName != null && !lastName.isBlank()) ? lastName : "";
        String fullName = (f + " " + l).trim();
        return fullName.isEmpty() ? "Vacant" : fullName;
    }
}