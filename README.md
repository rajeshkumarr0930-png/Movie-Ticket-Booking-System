# Movie Ticket Booking System

A lightweight, clean, thread-safe, and object-oriented Movie Ticket Booking System written in Java.

## Features
- **Clean Model-Service Architecture**: Separation of concerns between domain models (Seat, Movie, Theatre, Booking) and business actions (BookingService).
- **Custom Exceptions**: Specific exception handling for attempts to book already occupied seats.
- **Thread-Safety / Concurrency Control**: Prevents double-booking using thread-level locks (`synchronized`) per theatre context, ensuring that only one customer successfully books a seat during concurrent race conditions.
- **Incremental IDs**: Thread-safe incremental ticket booking IDs (`BK-1001`, `BK-1002`, etc.) generated atomically.

## Directory Structure
```text
MovieTicketBookingSystem/
│
├── src/
│   ├── Main.java
│   │
│   ├── model/
│   │   ├── Seat.java
│   │   ├── Booking.java
│   │   ├── Movie.java
│   │   └── Theatre.java
│   │
│   ├── service/
│   │   └── BookingService.java
│   │
│   ├── util/
│   │   └── BookingIdGenerator.java
│   │
│   └── exception/
│       └── SeatAlreadyBookedException.java
│
└── README.md
```

## How to Build and Run

You can build and run this project using standard command line tools.

### 1. Compile the Project
Open a terminal in the `MovieTicketBookingSystem` directory and run:

```bash
javac -d out src/exception/*.java src/util/*.java src/model/*.java src/service/*.java src/Main.java
```

This compiles all files and outputs the class files to the `out/` directory.

### 2. Run the Simulation
Run the following command to execute the main simulation:

```bash
java -cp out Main
```

This runs a predefined simulation demonstrating successful bookings, handling of custom double-booking exceptions, and a 4-thread concurrent booking race condition.
