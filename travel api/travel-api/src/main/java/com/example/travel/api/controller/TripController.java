package com.example.travel.api.controller;

import com.example.travel.api.entity.Trip;
import com.example.travel.api.repository.TripRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/api/trips")
    @RequiredArgsConstructor
    public class TripController {

        private final TripRepository tripRepo;

        @PostMapping
        public ResponseEntity<Trip> create(@Valid @RequestBody Trip trip) {
            return ResponseEntity.ok(tripRepo.save(trip));
        }

        @GetMapping
        public List<Trip> list() {
            return tripRepo.findAll();
        }
    }


