package com.apps.quantitymeasurement;

public class QualityManagemmentApp {

    public enum LengthUnit {
        FEET, INCHES
    }

    private final double value;
    private final LengthUnit unit;

    public Length(double value, LengthUnit unit) {
        this.value = value;
        this.unit = unit;
    }

    // Convert everything to inches for comparison
    private double toInches() {
        if (unit == LengthUnit.FEET) {
            return value * 12;
        }
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Length other = (Length) obj;
        return Double.compare(this.toInches(), other.toInches()) == 0;
    }
}