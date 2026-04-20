package com.ticketbook.psapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import com.ticketbook.psapp.dto.ShowDto;
import com.ticketbook.psapp.service.ShowService;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @GetMapping
    public ResponseEntity<List<ShowDto>> getShowsByCityAndMovie(
            @RequestParam String city,
            @RequestParam String movie) {
        List<ShowDto> results = showService.findByCityAndMovie(city, movie);
        return ResponseEntity.ok(results);
    }
}
