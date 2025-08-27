# Temperature Converter (Encapsulation Demo)

## Overview
This is a simple Java project that demonstrates Encapsulation by hiding the internal representation of temperature (stored in Celsius) and providing conversions between Celsius and Fahrenheit.

## Objective
Demonstrate Encapsulation in Java by:
- Hiding internal representation (temperature stored only in Celsius)
- Providing public methods to set/get values in both Celsius and Fahrenheit
- Ensuring conversion logic is handled internally

## Project Structure
```
TemperatureConverter/
.
├── src/
│ ├── main/java/org/example/TempConverter.java
│ ├── main/java/org/example/Main.java
│ └── test/java/TempConverterTest.java
└── pom.xml
└── checkstyle.xml
```

## Classes
- Main
    - uses TempConverter

- TempConverterTest
    - uses TempConverter

- TempConverter
    - private double celsius
    - public void setCelsius(final double c)
    - public double getCelsius()
    - public void setFahrenheit(final double f)
    - public double getFahrenheit()

## Author
Shreya Verma (112201007)