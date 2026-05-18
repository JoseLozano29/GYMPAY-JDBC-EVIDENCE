package com.gympay.model;

public class Plan {
    private int id;
    private String name;
    private double price;
    private int durationDays;
    private String description;

    public Plan() {}

    public Plan(int id, String name, double price, int durationDays) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.durationDays = durationDays;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("Plan{id=%d, name='%s', price=%.2f, duration=%d días}", id, name, price, durationDays);
    }
}