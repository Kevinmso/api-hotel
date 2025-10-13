package com.oliveira.hotel.data.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.sql.Date;

@Entity
@Table(name = "reservations")
@Data
public class Reservation {
    @Id
    @Column(name = "reservation_id")
    private Long reservationId;

    @Column(name = "room_id")
    private Long roomId;

    @Column(name = "guest_id")
    private Long guestId;

    @Column(name = "res_date")
    private Date resDate;
}