package com.remedios.estudo.curso.medicine;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;


public record DataUpdateMedicine(
        @NotNull
        Long id,
        String name,
        Method method,
        Laboratory laboratory
) {

}
