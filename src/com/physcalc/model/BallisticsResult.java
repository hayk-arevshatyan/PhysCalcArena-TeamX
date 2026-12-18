package com.physcalc.model;

// Բալիստիկայի հաշվարկի արդյունք
public class BallisticsResult {
    private double speed;      // սկզբնական արագություն (մ/վ)
    private double angle;      // արձակման անկյուն (աստիճան)
    private double gravity;    // ազատ անկման արագացում (մ/վ²)
    private double range;      // թռիչքի հեռավորություն (մ)

    public BallisticsResult(double speed, double angle, double gravity, double range) {
        this.speed = speed;
        this.angle = angle;
        this.gravity = gravity;
        this.range = range;
    }

    public double getSpeed() {
        return speed;
    }

    public double getAngle() {
        return angle;
    }

    public double getGravity() {
        return gravity;
    }

    public double getRange() {
        return range;
    }
}
