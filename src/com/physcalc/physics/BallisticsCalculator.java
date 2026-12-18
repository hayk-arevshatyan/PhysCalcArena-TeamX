package com.physcalc.physics;

import com.physcalc.model.BallisticsResult;

// Բալիստիկայի հաշվարկներ՝ R = v0² * sin(2θ) / g
public class BallisticsCalculator {

    // Հաշվում է միայն թռիչքի հեռավորությունը
    public double calculateRange(double speed, double angleDegrees, double gravity) {
        double angleRadians = Math.toRadians(angleDegrees);
        return (speed * speed * Math.sin(2 * angleRadians)) / gravity;
    }

    // Հաշվում է և վերադարձնում ամբողջական արդյունքը
    public BallisticsResult calculate(double speed, double angleDegrees, double gravity) {
        double range = calculateRange(speed, angleDegrees, gravity);
        return new BallisticsResult(speed, angleDegrees, gravity, range);
    }
}
