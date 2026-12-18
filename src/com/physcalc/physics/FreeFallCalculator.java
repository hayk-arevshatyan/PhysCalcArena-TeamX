package com.physcalc.physics;

import com.physcalc.model.FreeFallResult;

// Ազատ անկման հաշվարկներ՝ t = √(2h/g), v = √(2gh)
public class FreeFallCalculator {

    public double calculateTime(double height, double gravity) {
        return Math.sqrt(2 * height / gravity);
    }

    public double calculateFinalSpeed(double height, double gravity) {
        return Math.sqrt(2 * gravity * height);
    }

    public FreeFallResult calculate(double height, String planetName, double gravity) {
        double time = calculateTime(height, gravity);
        double speed = calculateFinalSpeed(height, gravity);
        return new FreeFallResult(height, planetName, gravity, time, speed);
    }
}
