package com.oliveira.hotel.web.controller;

import com.oliveira.hotel.model.RoomReservation;
import com.oliveira.hotel.service.RoomReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/occupancy")
public class RoomReservationController {
    private final RoomReservationService roomReservationService;

    public RoomReservationController(RoomReservationService roomReservationService) {
        this.roomReservationService = roomReservationService;
    }

    @GetMapping
    public String getReservations(@RequestParam(name="day", required = false) String date, Model model){
        LocalDate selectedDay = null;
        if(date == null || date.isEmpty()){
            selectedDay = LocalDate.now();
        }
        else{
            selectedDay = LocalDate.parse(date);
        }

        // adiciona atributo com a data no model
        model.addAttribute("selectedDay", selectedDay);

        List<RoomReservation> reservations = roomReservationService.getRoomReservationForDate(selectedDay);
        model.addAttribute("reservations", reservations);

        return "occupancy";
    }
}