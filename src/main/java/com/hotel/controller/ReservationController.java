package com.hotel.controller;

import com.hotel.entity.Reservation;
import com.hotel.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping
    public Reservation reserve(@RequestBody Reservation reservation) {
        return reservationService.reserve(reservation);
    }
}
