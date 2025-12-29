package com.remedios.estudo.curso.medicine;

import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DataGetMedicine(
        @NotNull
        Long id,
        @NotBlank
        String name,
        @Enumerated
        Method method,
        @NotBlank
        String batch,
        @Future
        LocalDate validate,
        @Enumerated
        Laboratory laboratory
) {

    public DataGetMedicine(Medicine medicine) {
        this(
                medicine.getId(),
                medicine.getName(),
                medicine.getMethod(),
                medicine.getBatch(),
                medicine.getValidate(),
                medicine.getLaboratory());
    }

}
