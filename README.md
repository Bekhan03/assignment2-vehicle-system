# Assignment 2: Vehicle Management System

## Project Overview
This project is a simple Vehicle Management System in Java for OOP Assignment 2. It models cars, motorcycles, and trucks and assigns drivers to them.

- Abstraction: `Vehicle` is an abstract class with `startEngine()` and `stopEngine()`.
- Inheritance: `Car`, `Motorcycle`, and `Truck` extend `Vehicle`.
- Composition & Aggregation: each `Vehicle` holds a `Driver`, and one `Driver` can be assigned to multiple vehicles.

## Class Hierarchy
- `Vehicle` (abstract): `protected String brand`, `protected int year`, `private Driver driver`, concrete `displayInfo()` and `displayDriver()`, abstract engine methods.
- `Car`: adds `doors` and `fuelType`, calls `super(brand, year)`, overrides engine and info methods.
- `Motorcycle`: adds `hasSidecar`, calls `super(brand, year)`, overrides engine and info methods.
- `Truck`: adds `capacity` and `numAxles`, calls `super(brand, year)`, overrides engine and info methods.
- `Driver`: stores `name` and `licenseNumber`, prints info via `displayDriverInfo()`.

Access modifiers: `protected` is used on `brand` and `year` for subclass access; `private` is used on the rest for encapsulation.

## How to Compile and Run
```bash
cd src
javac *.java
java Main
