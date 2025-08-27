package org.example;

/**
 * The entry point of the Temperature Converter application.
 * Demonstrates converting temperatures between Celsius and Fahrenheit.
 */
public class Main {
    /** Example Celsius temperature for testing. */
    private static final double TEST_CELSIUS = 100.0;

    /** Example Fahrenheit temperature for testing. */
    private static final double TEST_FAHRENHEIT = 32.0;

    /**
     * The main method of the program.
     *
     * @param args command-line arguments (not used here)
     */

    public static void main(final String[] args) {
        final TempConverter converter = new TempConverter();

        // Example 1: Set in Celsius
        // Field cannot be accessed directly outside the class as it is private field,
        // must use public methods (getCelsius(), setCelsius(),) to interact with it
        // double x = converter.celsius;
        converter.setCelsius(TEST_CELSIUS);
        System.out.println("Celsius: " + converter.getCelsius());
        System.out.println("In Fahrenheit: " + converter.getFahrenheit());


        // Example 2: Set in Fahrenheit
        converter.setFahrenheit(TEST_FAHRENHEIT);
        System.out.println("Fahrenheit: 32");
        System.out.println("In Celsius: " + converter.getCelsius());

    }
}
