package com.ticketbook.psapp.controller;

import com.ticketbook.psapp.model.Seat;
import com.ticketbook.psapp.service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @GetMapping("/screens/{screenId}/available-seats")
    public ResponseEntity<List<Seat>> listAvailableSeats(@PathVariable Long screenId, @PathVariable Long showId) {
        List<Seat> seats = seatService.getAvailableSeats(showId);
        return ResponseEntity.ok(seats);
    }
}

