# 🚌 Bus Ticket Booking System

A Java console-based Bus Ticket Booking System developed using Object-Oriented Programming (OOP) principles. The application manages passengers, buses, routes, trips, seat reservations and ticket bookings.

## 📌 Project Overview

The Bus Ticket Booking System provides a simple way to manage bus booking operations. It allows users to register passengers, add buses and routes, schedule trips, book tickets, calculate ticket prices and cancel bookings.

The project demonstrates the application of core Java OOP concepts, including encapsulation, abstraction, inheritance and polymorphism.

## ✨ Features

- **Passenger Management:** Register and view passenger details.
- **Bus Management:** Register buses with their registration numbers and seating capacities.
- **Route Management:** Add routes with origin, destination and distance.
- **Trip Scheduling:** Schedule trips using registered buses and routes.
- **Ticket Booking:** Book Standard and VIP tickets.
- **Seat Management:** Check seat availability and prevent duplicate seat reservations on the same trip.
- **Ticket Pricing:** Calculate prices based on ticket category.
- **Booking Cancellation:** Cancel bookings and release reserved seats.
- **Booking Records:** View registered passengers, scheduled trips and booking details.
- **Input Validation:** Prevent invalid data and illegal booking operations.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Collections Framework | Managing system records |
| ArrayList / Map / Set | Collection and record management |
| VS Code | Development environment |
| Git and GitHub | Version control and project hosting |

## 📂 Project Structure

```text
BusTicketBookingSystem/
│
├── src/
│   └── busticket/
│       ├── Main.java
│       ├── Passenger.java
│       ├── Bus.java
│       ├── Route.java
│       ├── Trip.java
│       ├── Ticket.java
│       ├── StandardTicket.java
│       ├── VIPTicket.java
│       ├── Booking.java
│       ├── BookingStatus.java
│       └── TicketBookingSystem.java
│
├── out/
│
├── .vscode/
│   └── settings.json
│
└── README.md
```

## 🧠 Object-Oriented Programming Concepts

### 1. Encapsulation
The class attributes are declared private to protect data. Public getters and controlled setters provide access to the data while enforcing validation.

### 2. Abstraction
The system provides public methods such as `registerPassenger()`, `scheduleTrip()`, `bookTicket()` and `cancelBooking()` while hiding internal implementation details.

### 3. Inheritance
The abstract `Ticket` class acts as the parent class for:
- `StandardTicket`
- `VIPTicket`

Both subclasses inherit common ticket attributes and behaviour.

### 4. Polymorphism
Both ticket subclasses override the `calculatePrice()` method.

- Standard Ticket: Returns the base fare.
- VIP Ticket: Returns the base fare plus the VIP surcharge.

This allows different ticket objects to be processed through a common `Ticket` reference.

## ⚙️ Installation and Setup

### Prerequisites

- Java Development Kit (JDK 17 or later).
- Visual Studio Code or another Java IDE.
- Git (optional, for cloning the repository).

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/BusTicketBookingSystem.git
```

### 2. Open the Project

Open the downloaded project folder in Visual Studio Code.

### 3. Compile the Application

Open the terminal in the project root directory and execute:

```powershell
javac -d out src/busticket/*.java
```

### 4. Run the Application

```powershell
java -cp out busticket.Main
```

## 🖥️ Application Menu

The application provides the following console menu:

```text
===== BUS TICKET BOOKING SYSTEM =====

1. Register Passenger
2. Register Bus
3. Register Route
4. Schedule Trip
5. View Trips
6. Book Ticket
7. Cancel Booking
8. View Bookings
9. View Passengers
10. View Buses
11. View Routes
0. Exit
```

Select an option by entering its corresponding number.

## 🧪 Data Integrity and Validation

The system includes validation mechanisms to maintain consistent booking records.

Examples include:

- Preventing duplicate passenger, bus, route, trip and booking identifiers.
- Rejecting invalid seating capacities and seat numbers.
- Preventing two bookings from reserving the same seat on one trip.
- Checking that passengers and trips exist before creating bookings.
- Preventing invalid booking status transitions.
- Releasing a seat when a confirmed booking is cancelled.

## 📋 Project Assumptions and Limitations

- The application represents one bus company.
- Each trip uses one registered bus and one registered route.
- Each bus has a fixed seating capacity.
- A passenger can make multiple bookings.
- Standard and VIP are the supported ticket categories.
- Data is stored in memory and is lost when the application closes.
- Payments are simulated through ticket-price calculations; no real payment processing is implemented.
- The application uses a console interface rather than a graphical user interface.

## 🚀 Future Improvements

Possible future enhancements include:

- Database integration for permanent record storage.
- Graphical user interface or web application.
- Secure online payment integration.
- Email and SMS booking notifications.
- Automated unit testing.
- Bus schedule conflict detection.
- Passenger booking history.

## 🎓 Academic Project

**Course:** CSC2105 – Object-Oriented Programming (Java)

**Project:** Bus Ticket Booking System

This project was developed as part of a practical assessment to demonstrate object-oriented analysis, design and implementation using Java.

## 👨‍💻 Author

**Name:** BOB ARUHO



---

*Developed with Java and Object-Oriented Programming principles.*