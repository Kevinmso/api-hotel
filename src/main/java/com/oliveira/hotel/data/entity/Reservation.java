package com.oliveira.hotel.data.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Table(name = "reservations")
@Data
@ToString
public class Reservation {
    @Id
    @Column(name = "reservation_id")
    private Long reservationId;

    @Column(name = "room_id")
    private int roomId;

    @Column(name = "guest_id")
    private int guestId;

    @Column(name = "res_date")
    private LocalDate resDate;
}