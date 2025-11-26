# Traffic System

A Java-based traffic management simulation that handles vehicle registration, traffic signal processing, and fine calculations for traffic violations.

## Features

- **Vehicle Registration**: Register different types of vehicles (Car, Bike, Truck, Ambulance)
- **Traffic Signal Processing**: Simulate traffic signals (Red, Yellow, Green)
- **Fine Calculation**: Calculate fines for traffic violations including:
  - Running red lights
  - Running yellow lights
  - Speeding violations
- **Emergency Vehicle Handling**: Emergency vehicles (e.g., Ambulance) are exempt from fines
- **Fine History**: Track and save fine history to a file

## Project Structure

```
TrafficSystem/
├── data/
│   └── fine_history.txt      # Stores fine history records
├── exceptions/
│   ├── InvalidSignalException.java
│   ├── OverSpeedException.java
│   └── VehicleNotFoundException.java
├── interfaces/
│   └── TrafficActions.java   # Interface defining vehicle actions
├── system/
│   ├── FineCalculator.java   # Calculates fines for violations
│   ├── TrafficSignal.java    # Traffic signal handling
│   └── TrafficSystemAdvanced.java  # Main application
└── vehicles/
    ├── Vehicle.java          # Abstract base class
    ├── Car.java
    ├── Bike.java
    ├── Truck.java
    ├── EmergencyVehicle.java
    └── Ambulance.java
```

## Requirements

- Java Development Kit (JDK) 8 or higher

## How to Compile

Navigate to the project root directory and compile all Java files:

```bash
javac exceptions/*.java interfaces/*.java vehicles/*.java system/*.java
```

## How to Run

Run the main application:

```bash
java system.TrafficSystemAdvanced
```

## Usage

When you run the application, you'll see a menu with the following options:

1. **Register & Process Vehicle**: Register a new vehicle and process traffic violations
2. **View Registry Report**: Display all registered vehicles
3. **View Fine History**: Show all fines issued
4. **Save Fine History to File**: Save fine records to `data/fine_history.txt`
5. **Read Fine History File**: Read and display saved fine history
6. **Exit**: Exit the application

## Traffic Rules

- Stop at Red lights
- Slow down at Yellow lights
- Obey Speed Limits
- Emergency vehicles have priority

## Fine Structure

| Violation | Fine (Rs) |
|-----------|-----------|
| Red Signal | 50 |
| Yellow Signal | 50 |
| Over Speed | 1 per km/h over limit |
