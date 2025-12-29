package com.remedios.estudo.curso.medicine;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DataCreateMedicine(
        @NotBlank
        String name,
        @Enumerated
        Method method,
        @NotBlank
        String batch,
        @Future 
        LocalDate validate,
        @NotNull
        Integer quantity,
        @Enumerated
        Laboratory laboratory

) {}

