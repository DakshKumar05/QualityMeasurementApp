package com.apps.quantitymeasurement;

public class QualityManagementApp {

    // Example inner class (similar to your Feet class idea)
    public static class Quality {
        private final int value;

        public Quality(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Quality quality = (Quality) obj;
            return value == quality.value;
        }
    }
}