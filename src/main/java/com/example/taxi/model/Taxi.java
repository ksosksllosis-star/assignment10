package com.example.taxi.model;

public class Taxi {

    private int id;
    private String plate;
    private String brand;
    private double rating;
    private String taxiType;
    private Integer discountPercent;
    private Boolean hasWater;

    public Taxi() {
    }

    public Taxi(int id, String plate, String brand,
                double rating, String taxiType,
                Integer discountPercent, Boolean hasWater) {
        this.id = id;
        this.plate = plate;
        this.brand = brand;
        this.rating = rating;
        this.taxiType = taxiType;
        this.discountPercent = discountPercent;
        this.hasWater = hasWater;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getTaxiType() {
        return taxiType;
    }

    public void setTaxiType(String taxiType) {
        this.taxiType = taxiType;
    }

    public Integer getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Integer discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Boolean getHasWater() {
        return hasWater;
    }

    public void setHasWater(Boolean hasWater) {
        this.hasWater = hasWater;
    }
}