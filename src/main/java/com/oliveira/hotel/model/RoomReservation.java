package com.oliveira.hotel.model;

import lombok.Data;

import java.sql.Date;

/* Reúne atributos de Guest, Room e Reservation */
@Data
public class RoomReservation {
    private long roomId;
    private String roomName;
    private String roomNumber;
    private long reservationId;
    private long guestId;
    private Date reservationDate;
    private String firstName;
    private String lastName;
}