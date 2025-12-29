package com.remedios.estudo.curso.medicine;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity(name = "Medicines")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Table(name = "medicine")
public class Medicine {


    public Medicine(DataCreateMedicine data) {
        this.name = data.name();
        this.method = data.method();
        this.batch = data.batch();
        this.validate =  data.validate();
        this.laboratory  = data.laboratory();
        this.quantity = data.quantity();
        this.active = true;
    }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Method method;

    private String batch;
    private Integer quantity;
    private LocalDate validate;

    @Enumerated(EnumType.STRING)
    private Laboratory laboratory;
    private Boolean active;

    public void update(DataUpdateMedicine data) {
        this.name = data.name() != null ? data.name() : this.name;
        this.method = data.method() != null ? data.method() : this.method;
        this.laboratory = data.laboratory() != null ? data.laboratory() : this.laboratory;
    }

    public void disable() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }
}

