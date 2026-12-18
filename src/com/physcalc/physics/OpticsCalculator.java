package com.physcalc.physics;

import com.physcalc.model.RefractionResult;

// Օպտիկայի հաշվարկներ՝ Սնելիուսի օրենք n1*sin(θ1) = n2*sin(θ2)
public class OpticsCalculator {

    // Վերադարձնում է sin(θ2) արժեքը (եթե > 1, ապա բեկում չկա)
    public double calculateSinRefracted(double n1, double n2, double incidentAngle) {
        double sinIncident = Math.sin(Math.toRadians(incidentAngle));
        return (n1 * sinIncident) / n2;
    }

    // Կրիտիկական անկյունը՝ θc = arcsin(n2 / n1), աստիճաններով
    public double calculateCriticalAngle(double n1, double n2) {
        return Math.toDegrees(Math.asin(n2 / n1));
    }

    public RefractionResult calculate(String name1, double n1, String name2, double n2,
                                      double incidentAngle) {
        double sinRefracted = calculateSinRefracted(n1, n2, incidentAngle);
        boolean totalReflection = sinRefracted > 1;

        double refractedAngle = 0;
        if (!totalReflection) {
            refractedAngle = Math.toDegrees(Math.asin(sinRefracted));
        }

        // Կրիտիկական անկյուն գոյություն ունի միայն երբ n1 > n2
        boolean hasCritical = n1 > n2;
        double criticalAngle = 0;
        if (hasCritical) {
            criticalAngle = calculateCriticalAngle(n1, n2);
        }

        return new RefractionResult(name1, name2, n1, n2, incidentAngle,
                refractedAngle, totalReflection, hasCritical, criticalAngle);
    }
}
