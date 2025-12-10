# Flight Reservation System

A simple console-based flight reservation system built in Java using Maven.

## How to run

1. Import the project as a Maven project in Eclipse.
2. Ensure JDK 17+ is configured (or your chosen version).
3. Run the `Main` class:
   - `src/main/java/com/example/flight/Main.java`

## Features

- Search flights by destination and date
- Book flights with seat availability checks
- View reservations by customer name
- Unit tests for `FlightService` using JUnit 5

## Design Considerations

- **In-memory storage**: Uses lists instead of a database for simplicity.
- **Validation**: Prevents overbooking by checking available seats.
- **Testability**: Core logic is in `FlightService`, which is unit tested.
