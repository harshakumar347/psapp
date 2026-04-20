package com.ticketbook.psapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import com.ticketbook.psapp.service.BookingService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.OptimisticLockException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    public ResponseEntity<String> bookSeat(@RequestParam Long showId, @RequestParam Long seatId) {
      
         String result = bookingService.bookSeat(showId, seatId);
            return ResponseEntity.ok(result);
        
    }
    
}
