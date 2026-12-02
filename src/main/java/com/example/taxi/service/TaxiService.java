package com.example.taxi.service;

import com.example.taxi.model.Taxi;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaxiService {

    private final JdbcTemplate jdbcTemplate;

    public TaxiService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Taxi> getAllTaxis() {
        return jdbcTemplate.query(
                "SELECT * FROM PUBLIC.TAXI ORDER BY id",
                new BeanPropertyRowMapper<>(Taxi.class)
        );
    }

    public Taxi getTaxiById(int id) {
        List<Taxi> taxis = jdbcTemplate.query(
                "SELECT * FROM PUBLIC.TAXI WHERE id = ?",
                new BeanPropertyRowMapper<>(Taxi.class),
                id
        );

        return taxis.isEmpty() ? null : taxis.get(0);
    }

    public Taxi addTaxi(Taxi taxi) {
        if (getTaxiById(taxi.getId()) != null) {
            return null;
        }

        jdbcTemplate.update(
                "INSERT INTO PUBLIC.TAXI " +
                        "(id, plate, brand, rating, taxi_type, discount_percent, has_water) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)",
                taxi.getId(),
                taxi.getPlate(),
                taxi.getBrand(),
                taxi.getRating(),
                taxi.getTaxiType(),
                taxi.getDiscountPercent(),
                taxi.getHasWater()
        );

        return taxi;
    }

    public Taxi updateTaxi(int id, Taxi newTaxi) {
        if (getTaxiById(id) == null) {
            return null;
        }

        jdbcTemplate.update(
                "UPDATE PUBLIC.TAXI SET plate = ?, brand = ?, " +
                        "rating = ?, taxi_type = ?, discount_percent = ?, " +
                        "has_water = ? WHERE id = ?",
                newTaxi.getPlate(),
                newTaxi.getBrand(),
                newTaxi.getRating(),
                newTaxi.getTaxiType(),
                newTaxi.getDiscountPercent(),
                newTaxi.getHasWater(),
                id
        );

        return getTaxiById(id);
    }

    public boolean deleteTaxi(int id) {
        return jdbcTemplate.update(
                "DELETE FROM PUBLIC.TAXI WHERE id = ?",
                id
        ) > 0;
    }
}