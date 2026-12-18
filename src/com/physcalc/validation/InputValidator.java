package com.physcalc.validation;

// Մուտքային տվյալների ստուգման պարզ մեթոդներ
public class InputValidator {

    // Ստուգում է՝ տեքստը թիվ է, թե ոչ (ընդունում է նաև ստորակետ՝ 9,81)
    public boolean isNumber(String text) {
        if (text == null) {
            return false;
        }
        String cleaned = text.trim().replace(',', '.');
        if (cleaned.isEmpty()) {
            return false;
        }
        try {
            double value = Double.parseDouble(cleaned);
            // NaN և անվերջություն չենք ընդունում
            return !Double.isNaN(value) && !Double.isInfinite(value);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Տեքստը վերածում է թվի (նախապես պետք է ստուգել isNumber-ով)
    public double toNumber(String text) {
        return Double.parseDouble(text.trim().replace(',', '.'));
    }

    // Թիվը դրական է (զրոյից մեծ)
    public boolean isPositive(double value) {
        return value > 0;
    }

    // Բալիստիկայի անկյուն՝ 0 < անկյուն <= 90
    public boolean isLaunchAngleValid(double angle) {
        return angle > 0 && angle <= 90;
    }

    // Օպտիկայի անկման անկյուն՝ 0 < անկյուն < 90
    public boolean isIncidentAngleValid(double angle) {
        return angle > 0 && angle < 90;
    }

    // Մենյուի ընտրությունը՝ 1..max ամբողջ թիվ
    public boolean isMenuChoiceValid(String text, int max) {
        if (text == null) {
            return false;
        }
        String cleaned = text.trim();
        if (cleaned.length() != 1) {
            return false;
        }
        char c = cleaned.charAt(0);
        return c >= '1' && c <= ('0' + max);
    }
}
