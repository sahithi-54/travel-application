package com.example.travel.api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor

    public class Destination {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank
        private String name;

        @NotNull
        private LocalDate startDate;

        @NotNull
        private LocalDate endDate;

        @PrePersist
        @PreUpdate
        public void validateDates() {
            if (startDate.isAfter(endDate)) {
                throw new IllegalArgumentException("Start must be before end date");
            }
        }
    }



