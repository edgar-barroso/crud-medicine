package com.remedios.estudo.curso.controllers;


import com.remedios.estudo.curso.medicine.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController()
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DataGetMedicine> create(@RequestBody DataCreateMedicine data, UriComponentsBuilder uriBuilder) {
        Medicine medicine = new Medicine(data);
        this.medicineRepository.save(medicine);
        var uri = uriBuilder.path("/medicine/{id}").buildAndExpand(medicine.getId()).toUri();
        return ResponseEntity.created(uri).body(new DataGetMedicine(medicine));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DataGetMedicine> getById(@PathVariable Long id) {
        Medicine medicine = this.medicineRepository.getReferenceById(id);
        return ResponseEntity.ok(new DataGetMedicine(medicine));
    }

    @GetMapping
    public ResponseEntity<List<DataGetMedicine>>  findAll() {
        List<DataGetMedicine> data = this.medicineRepository.findAllByActiveTrue().stream().map(DataGetMedicine::new).toList();
        return ResponseEntity.ok(data);
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DataGetMedicine> update(@RequestBody DataUpdateMedicine data) {
        Medicine medicine = this.medicineRepository.getReferenceById(data.id());
        medicine.update(data);
        DataGetMedicine responseData = new DataGetMedicine(medicine);
        return ResponseEntity.ok(responseData);

    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.medicineRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("disable/{id}")
    @Transactional
    public ResponseEntity<Void> disable(@PathVariable Long id) {
        Medicine medicine = this.medicineRepository.getReferenceById(id);
        medicine.disable();
        return ResponseEntity.noContent().build();
    }

    @PutMapping("activate/{id}")
    @Transactional
    public ResponseEntity<Void> activate(@PathVariable Long id) {
        Medicine medicine = this.medicineRepository.getReferenceById(id);
        medicine.activate();
        return ResponseEntity.noContent().build();
    }

}
