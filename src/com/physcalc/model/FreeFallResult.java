package com.physcalc.model;

// Ազատ անկման հաշվարկի արդյունք
public class FreeFallResult {
    private double height;       // բարձրություն (մ)
    private String planetName;   // մոլորակի անվանում
    private double gravity;      // ազատ անկման արագացում (մ/վ²)
    private double time;         // անկման ժամանակ (վ)
    private double finalSpeed;   // վերջնական արագություն (մ/վ)

    public FreeFallResult(double height, String planetName, double gravity, double time, double finalSpeed) {
        this.height = height;
        this.planetName = planetName;
        this.gravity = gravity;
        this.time = time;
        this.finalSpeed = finalSpeed;
    }

    public double getHeight() {
        return height;
    }

    public String getPlanetName() {
        return planetName;
    }

    public double getGravity() {
        return gravity;
    }

    public double getTime() {
        return time;
    }

    public double getFinalSpeed() {
        return finalSpeed;
    }
}
