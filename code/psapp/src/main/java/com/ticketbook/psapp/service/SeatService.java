package com.ticketbook.psapp.service;

import com.ticketbook.psapp.model.Seat;
import com.ticketbook.psapp.repository.SeatRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;

    public SeatService(@Autowired SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    @Transactional(readOnly = true)
    public List<Seat> getAvailableSeats( Long showId) {
        return seatRepository.findAvailableByScreenId( showId);
    }
}