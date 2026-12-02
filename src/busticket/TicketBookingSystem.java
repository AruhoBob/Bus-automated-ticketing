
package busticket;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class TicketBookingSystem {

    private final Map<String, Passenger> passengers = new LinkedHashMap<>();
    private final Map<String, Bus> buses = new LinkedHashMap<>();
    private final Map<String, Route> routes = new LinkedHashMap<>();
    private final Map<String, Trip> trips = new LinkedHashMap<>();
    private final Map<String, Booking> bookings = new LinkedHashMap<>();

    public void registerPassenger(Passenger passenger) {
        if (passenger == null) {
            throw new IllegalArgumentException("Passenger is required");
        }
        if (passengers.containsKey(passenger.getPassengerId())) {
            throw new IllegalArgumentException("Passenger ID already exists");
        }
        passengers.put(passenger.getPassengerId(), passenger);
    }

    public void registerBus(Bus bus) {
        if (bus == null) {
            throw new IllegalArgumentException("Bus is required");
        }
        if (buses.containsKey(bus.getBusId())) {
            throw new IllegalArgumentException("Bus ID already exists");
        }
        
        buses.put(bus.getBusId(), bus);
    }

    public void registerRoute(Route route) {
        if (route == null) {
            throw new IllegalArgumentException("Route is required");
        }
        if (routes.containsKey(route.getRouteId())) {
            throw new IllegalArgumentException("Route ID already exists");
        }
        routes.put(route.getRouteId(), route);
    }

    public void scheduleTrip(String tripId, LocalDate date, LocalTime time,
                             String busId, String routeId) {

        if (trips.containsKey(tripId)) {
            throw new IllegalArgumentException("Trip ID already exists");
        }

        Bus bus = buses.get(busId);
        Route route = routes.get(routeId);

        if (bus == null) {
            throw new IllegalArgumentException("Bus not found");
        }
        if (route == null) {
            throw new IllegalArgumentException("Route not found");
        }

        Trip trip = new Trip(tripId, date, time, bus, route);
        trips.put(tripId, trip);
    }

    public Booking bookTicket(String bookingId, String ticketId,
                              String passengerId, String tripId,
                              int seatNumber, double baseFare,
                              String ticketType, double vipSurcharge) {

        if (bookings.containsKey(bookingId)) {
            throw new IllegalArgumentException("Booking ID already exists");
        }

        for (Booking existing : bookings.values()) {
            if (existing.getTicket().getTicketId().equals(ticketId)) {
                throw new IllegalArgumentException("Ticket ID already exists");
            }
        }

        Passenger passenger = passengers.get(passengerId);
        Trip trip = trips.get(tripId);

        if (passenger == null) {
            throw new IllegalArgumentException("Passenger not found");
        }
        if (trip == null) {
            throw new IllegalArgumentException("Trip not found");
        }
        if (!trip.isSeatAvailable(seatNumber)) {
            throw new IllegalArgumentException("Seat is unavailable or invalid");
        }

        Ticket ticket;

        if (ticketType.equalsIgnoreCase("STANDARD")) {
            ticket = new StandardTicket(ticketId, seatNumber, baseFare);
        } else if (ticketType.equalsIgnoreCase("VIP")) {
            ticket = new VIPTicket(ticketId, seatNumber, baseFare, vipSurcharge);
        } else {
            throw new IllegalArgumentException("Choose STANDARD or VIP");
        }

        Booking booking = new Booking(bookingId, passenger, trip, ticket);
        booking.confirmBooking();

        bookings.put(bookingId, booking);
        return booking;
    }

    public void cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);

        if (booking == null) {
            throw new IllegalArgumentException("Booking not found");
        }

        booking.cancelBooking();
    }

    public void displayAllTrips() {
        if (trips.isEmpty()) {
            System.out.println("No trips have been scheduled.");
            return;
        }

        for (Trip trip : trips.values()) {
            trip.displayTripDetails();
        }
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings have been made.");
            return;
        }

        for (Booking booking : bookings.values()) {
            booking.displayBookingDetails();
        }
    }

    public void displayAllPassengers() {
        if (passengers.isEmpty()) {
            System.out.println("No passengers registered.");
            return;
        }

        for (Passenger passenger : passengers.values()) {
            passenger.displayDetails();
            System.out.println("--------------------");
        }
    }

    public void displayAllBuses() {
        if (buses.isEmpty()) {
            System.out.println("No buses registered.");
            return;
        }

        for (Bus bus : buses.values()) {
            bus.displayDetails();
            System.out.println("--------------------");
        }
    }

    public void displayAllRoutes() {
        if (routes.isEmpty()) {
            System.out.println("No routes registered.");
            return;
        }

        for (Route route : routes.values()) {
            route.displayRoute();
            System.out.println("--------------------");
        }
    }
}
