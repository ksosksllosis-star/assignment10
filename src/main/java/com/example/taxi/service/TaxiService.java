package com.example.taxi.service;

import com.example.taxi.model.Taxi;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaxiService {

    private final List<Taxi> taxis = new ArrayList<>();

    public TaxiService() {
        taxis.add(new Taxi(1, "09 677 RFB", "Hyundai",
                4.2, "Economy", 10, null));

        taxis.add(new Taxi(2, "02 327 BVZ", "Mercedes",
                4.9, "Luxury", null, true));

        taxis.add(new Taxi(3, "01 456 ABC", "Toyota",
                4.6, "Economy", 5, null));
    }

    // Read all taxis
    public List<Taxi> getAllTaxis() {
        return taxis;
    }

    // Find taxi by ID
    public Taxi getTaxiById(int id) {
        for (Taxi taxi : taxis) {
            if (taxi.getId() == id) {
                return taxi;
            }
        }
        return null;
    }

    // Add a new taxi
    public Taxi addTaxi(Taxi taxi) {
        if (getTaxiById(taxi.getId()) != null) {
            return null;
        }

        taxis.add(taxi);
        return taxi;
    }

    // Update taxi information
    public Taxi updateTaxi(int id, Taxi newTaxi) {
        Taxi taxi = getTaxiById(id);

        if (taxi == null) {
            return null;
        }

        taxi.setPlate(newTaxi.getPlate());
        taxi.setBrand(newTaxi.getBrand());
        taxi.setRating(newTaxi.getRating());
        taxi.setTaxiType(newTaxi.getTaxiType());
        taxi.setDiscountPercent(newTaxi.getDiscountPercent());
        taxi.setHasWater(newTaxi.getHasWater());

        return taxi;
    }

    // Delete taxi
    public boolean deleteTaxi(int id) {
        Taxi taxi = getTaxiById(id);

        if (taxi == null) {
            return false;
        }

        return taxis.remove(taxi);
    }
}