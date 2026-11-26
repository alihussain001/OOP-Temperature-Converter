/*
 * Temperature class - stores a temperature value and its unit.
 * Demonstrates encapsulation: private fields with public getters.
 */
package temperatureConverter;

public class Temperature {

    // Encapsulation: private instance variables
    private double value;
    private String unit;

    // Valid units stored in an array (demonstrates arrays)
    private static final String[] VALID_UNITS = {"Celsius", "Fahrenheit", "Kelvin", "Rankine"};

    // Constructor initializes temperature data
    public Temperature(double value, String unit) {
        // Validate unit using a loop over the array
        if (!isValidUnit(unit)) {
            throw new IllegalArgumentException("Invalid temperature unit.");
        }

        // Validate numeric input
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Temperature must be a finite number.");
        }

        // Validate physically impossible temperatures
        if (unit.equals("Kelvin") && value < 0) {
            throw new IllegalArgumentException("Kelvin cannot be negative.");
        }
        if (unit.equals("Rankine") && value < 0) {
            throw new IllegalArgumentException("Rankine cannot be negative.");
        }
        if (unit.equals("Celsius") && value < -273.15) {
            throw new IllegalArgumentException("Celsius cannot be below -273.15.");
        }
        if (unit.equals("Fahrenheit") && value < -459.67) {
            throw new IllegalArgumentException("Fahrenheit cannot be below -459.67.");
        }

        this.value = value;
        this.unit = unit;
    }

    // Getter methods
    public double getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    // Check whether a unit is valid (uses a loop - demonstrates loops)
    private boolean isValidUnit(String unit) {
        for (int i = 0; i < VALID_UNITS.length; i++) {
            if (VALID_UNITS[i].equals(unit)) {
                return true;
            }
        }
        return false;
    }

    // Convert this temperature to Celsius (intermediate unit)
    private double toCelsius() {
        switch (unit) {
            case "Celsius":
                return value;
            case "Fahrenheit":
                return (value - 32) * 5.0 / 9.0;
            case "Kelvin":
                return value - 273.15;
            case "Rankine":
                return (value - 491.67) * 5.0 / 9.0;
            default:
                return value;
        }
    }

    // Convert this temperature to the target unit
    public double convertTo(String targetUnit) {
        if (!isValidUnit(targetUnit)) {
            throw new IllegalArgumentException("Invalid target unit.");
        }

        double celsius = toCelsius();

        switch (targetUnit) {
            case "Celsius":
                return celsius;
            case "Fahrenheit":
                return celsius * 9.0 / 5.0 + 32;
            case "Kelvin":
                return celsius + 273.15;
            case "Rankine":
                return (celsius + 273.15) * 9.0 / 5.0;
            default:
                return celsius;
        }
    }
}
