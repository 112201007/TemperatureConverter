package org.example;

/**
 * Class to convert between Celsius and Fahrenheit.
 * Demonstrates encapsulation by keeping Celsius as the internal representation
 * and providing setter/getter methods for both Celsius and Fahrenheit.
 */
public class TempConverter {

    /** Factor for converting Celsius to Fahrenheit. */
    private static final double NINE_OVER_FIVE = 9.0 / 5.0;

    /** Factor for converting Fahrenheit to Celsius. */
    private static final double FIVE_OVER_NINE = 5.0 / 9.0;

    /** Freezing point of water in Fahrenheit. */
    private static final double FREEZING_POINT_F = 32.0;

    /**
     * Stores the temperature in Celsius.
     */
    private double celsius;

    /**
     * Sets the temperature in Celsius.
     * @param c temperature in Celsius
     */
    public void setCelsius(final double c) {
        this.celsius = c;
    }

    /**
     * Returns the temperature in Celsius.
     * @return temperature in Celsius
     */
    public double getCelsius() {
        return celsius;
    }

    /**
     * Sets the temperature in Fahrenheit, internally converting to Celsius.
     * @param f temperature in Fahrenheit
     */
    public void setFahrenheit(final double f) {
        this.celsius = (f - FREEZING_POINT_F) * FIVE_OVER_NINE;
    }

    /**
     * Returns the temperature in Fahrenheit.
     * @return temperature in Fahrenheit
     */
    public double getFahrenheit() {
        return (celsius * NINE_OVER_FIVE) + FREEZING_POINT_F;
    }
}
