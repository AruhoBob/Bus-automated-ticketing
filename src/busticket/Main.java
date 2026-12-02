
package busticket;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    private static final Scanner input = new Scanner(System.in);
    private static final TicketBookingSystem system = new TicketBookingSystem();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== BUS TICKET BOOKING SYSTEM =====");
            System.out.println("1. Register Passenger");
            System.out.println("2. Register Bus");
            System.out.println("3. Register Route");
            System.out.println("4. Schedule Trip");
            System.out.println("5. View Trips");
            System.out.println("6. Book Ticket");
            System.out.println("7. Cancel Booking");
            System.out.println("8. View Bookings");
            System.out.println("9. View Passengers");
            System.out.println("10. View Buses");
            System.out.println("11. View Routes");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            try {
                switch (choice) {
                    case 1 -> registerPassenger();
                    case 2 -> registerBus();
                    case 3 -> registerRoute();
                    case 4 -> scheduleTrip();
                    case 5 -> system.displayAllTrips();
                    case 6 -> bookTicket();
                    case 7 -> cancelBooking();
                    case 8 -> system.displayAllBookings();
                    case 9 -> system.displayAllPassengers();
                    case 10 -> system.displayAllBuses();
                    case 11 -> system.displayAllRoutes();
                    case 0 -> System.out.println("Thank you for using the system.");
                    default -> System.out.println("Invalid menu choice.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operation failed: " + e.getMessage());
            }

        } while (choice != 0);

        input.close();
    }

    private static void registerPassenger() {
        System.out.print("Enter passenger ID: ");
        String id = input.nextLine();

        System.out.print("Enter full name: ");
        String name = input.nextLine();

        System.out.print("Enter phone number: ");
        String phone = input.nextLine();

        system.registerPassenger(new Passenger(id, name, phone));
        System.out.println("Passenger registered successfully.");
    }

    private static void registerBus() {
        System.out.print("Enter bus ID: ");
        String id = input.nextLine();

        System.out.print("Enter registration number: ");
        String registration = input.nextLine();

        System.out.print("Enter seating capacity: ");
        int capacity = readInt();

        system.registerBus(new Bus(id, registration, capacity));
        System.out.println("Bus registered successfully.");
    }

    private static void registerRoute() {
        System.out.print("Enter route ID: ");
        String id = input.nextLine();

        System.out.print("Enter origin: ");
        String origin = input.nextLine();

        System.out.print("Enter destination: ");
        String destination = input.nextLine();

        System.out.print("Enter distance in kilometres: ");
        double distance = readDouble();

        system.registerRoute(new Route(id, origin, destination, distance));
        System.out.println("Route registered successfully.");
    }

    private static void scheduleTrip() {
        System.out.print("Enter trip ID: ");
        String tripId = input.nextLine();

        System.out.print("Enter bus ID: ");
        String busId = input.nextLine();

        System.out.print("Enter route ID: ");
        String routeId = input.nextLine();

        System.out.print("Enter departure date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(input.nextLine());

        System.out.print("Enter departure time (HH:MM): ");
        LocalTime time = LocalTime.parse(input.nextLine());

        system.scheduleTrip(tripId, date, time, busId, routeId);
        System.out.println("Trip scheduled successfully.");
    }

    private static void bookTicket() {
        System.out.print("Enter booking ID: ");
        String bookingId = input.nextLine();

        System.out.print("Enter ticket ID: ");
        String ticketId = input.nextLine();

        System.out.print("Enter passenger ID: ");
        String passengerId = input.nextLine();

        System.out.print("Enter trip ID: ");
        String tripId = input.nextLine();

        System.out.print("Enter seat number: ");
        int seat = readInt();

        System.out.print("Enter base fare: ");
        double fare = readDouble();

        System.out.print("Enter ticket type (STANDARD/VIP): ");
        String type = input.nextLine();

        double surcharge = 0;

        if (type.equalsIgnoreCase("VIP")) {
            System.out.print("Enter VIP surcharge: ");
            surcharge = readDouble();
        }

        Booking booking = system.bookTicket(
                bookingId, ticketId, passengerId, tripId,
                seat, fare, type, surcharge
        );

        System.out.println("Ticket booked successfully.");
        System.out.println("Total price: " + booking.getTicket().calculatePrice());
    }

    private static void cancelBooking() {
        System.out.print("Enter booking ID to cancel: ");
        String bookingId = input.nextLine();

        system.cancelBooking(bookingId);
    }

    private static int readInt() {
        int value = Integer.parseInt(input.nextLine().trim());
        return value;
    }

    private static double readDouble() {
        double value = Double.parseDouble(input.nextLine().trim());

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Enter a valid number.");
        }

        return value;
    }
}
