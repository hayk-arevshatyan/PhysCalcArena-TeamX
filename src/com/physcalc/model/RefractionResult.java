package com.physcalc.model;

// Լույսի բեկման հաշվարկի արդյունք
public class RefractionResult {
    private String medium1Name;
    private String medium2Name;
    private double n1;
    private double n2;
    private double incidentAngle;     // անկման անկյուն (աստիճան)
    private double refractedAngle;    // բեկման անկյուն (աստիճան)
    private boolean totalReflection;  // լրիվ ներքին անդրադարձում կա՞
    private boolean hasCriticalAngle; // կրիտիկական անկյուն կա՞ (n1 > n2)
    private double criticalAngle;     // կրիտիկական անկյուն (աստիճան)

    public RefractionResult(String medium1Name, String medium2Name, double n1, double n2,
                            double incidentAngle, double refractedAngle,
                            boolean totalReflection, boolean hasCriticalAngle,
                            double criticalAngle) {
        this.medium1Name = medium1Name;
        this.medium2Name = medium2Name;
        this.n1 = n1;
        this.n2 = n2;
        this.incidentAngle = incidentAngle;
        this.refractedAngle = refractedAngle;
        this.totalReflection = totalReflection;
        this.hasCriticalAngle = hasCriticalAngle;
        this.criticalAngle = criticalAngle;
    }

    public String getMedium1Name() {
        return medium1Name;
    }

    public String getMedium2Name() {
        return medium2Name;
    }

    public double getN1() {
        return n1;
    }

    public double getN2() {
        return n2;
    }

    public double getIncidentAngle() {
        return incidentAngle;
    }

    public double getRefractedAngle() {
        return refractedAngle;
    }

    public boolean isTotalReflection() {
        return totalReflection;
    }

    public boolean hasCriticalAngle() {
        return hasCriticalAngle;
    }

    public double getCriticalAngle() {
        return criticalAngle;
    }
}
