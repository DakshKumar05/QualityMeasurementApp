package com.apps.quantitymeasurement;

public class  QualityManagementApp{

    // --- FEET CLASS ---
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        public double toInches() {
            return value * 12;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;

            // Compare with Feet
            if (obj instanceof Feet) {
                Feet other = (Feet) obj;
                return Double.compare(this.value, other.value) == 0;
            }

            // Compare with Inches
            if (obj instanceof Inches) {
                Inches other = (Inches) obj;
                return Double.compare(this.toInches(), other.getValue()) == 0;
            }

            return false;
        }
    }

    // --- INCHES CLASS ---
    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        public double toFeet() {
            return value / 12;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null) return false;

            // Compare with Inches
            if (obj instanceof Inches) {
                Inches other = (Inches) obj;
                return Double.compare(this.value, other.value) == 0;
            }

            // Compare with Feet
            if (obj instanceof Feet) {
                Feet other = (Feet) obj;
                return Double.compare(this.value, other.toInches()) == 0;
            }

            return false;
        }
    }

    // --- STATIC METHODS (as per UC2) ---
    public static boolean compareFeet(double a, double b) {
        return new Feet(a).equals(new Feet(b));
    }

    public static boolean compareInches(double a, double b) {
        return new Inches(a).equals(new Inches(b));
    }

    public static boolean compareFeetAndInches(double feet, double inches) {
        return new Feet(feet).equals(new Inches(inches));
    }

    // --- MAIN METHOD ---
    public static void main(String[] args) {
        System.out.println("1.0 inch vs 1.0 inch: " + compareInches(1.0, 1.0));
        System.out.println("1.0 ft vs 1.0 ft: " + compareFeet(1.0, 1.0));
        System.out.println("1.0 ft vs 12 inches: " + compareFeetAndInches(1.0, 12.0));
    }
}