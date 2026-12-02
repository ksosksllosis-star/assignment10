package com.example.taxi.controller;

import com.example.taxi.model.Taxi;
import com.example.taxi.service.TaxiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taxis")
public class TaxiController {

    private final TaxiService taxiService;

    public TaxiController(TaxiService taxiService) {
        this.taxiService = taxiService;
    }

    // Get all taxis
    @GetMapping
    public List<Taxi> getAllTaxis() {
        return taxiService.getAllTaxis();
    }

    // Get taxi by ID
    @GetMapping("/{id}")
    public ResponseEntity<Taxi> getTaxiById(@PathVariable int id) {
        Taxi taxi = taxiService.getTaxiById(id);

        if (taxi == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(taxi);
    }

    // Add taxi
    @PostMapping
    public ResponseEntity<Taxi> addTaxi(@RequestBody Taxi taxi) {
        Taxi added = taxiService.addTaxi(taxi);

        if (added == null) {
            return ResponseEntity.status(409).build();
        }

        return ResponseEntity.status(201).body(added);
    }

    // Update taxi
    @PutMapping("/{id}")
    public ResponseEntity<Taxi> updateTaxi(@PathVariable int id,
                                           @RequestBody Taxi taxi) {
        Taxi updated = taxiService.updateTaxi(id, taxi);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // Delete taxi
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaxi(@PathVariable int id) {
        if (!taxiService.deleteTaxi(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}