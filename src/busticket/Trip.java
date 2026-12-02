
package busticket;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class Trip {

    private final String tripId;
    private final LocalDate departureDate;
    private final LocalTime departureTime;
    private final Bus bus;
    private final Route route;

    // Stores the seat numbers already reserved
    private final Set<Integer> bookedSeats;

    public Trip(String tripId, LocalDate departureDate,
                LocalTime departureTime, Bus bus, Route route) {

        if (tripId == null || tripId.isBlank()) {
            throw new IllegalArgumentException("Trip ID is required");
        }

        if (departureDate == null || departureDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid departure date");
        }

        if (departureTime == null) {
            throw new IllegalArgumentException("Departure time is required");
        }

        if (bus == null || route == null) {
            throw new IllegalArgumentException("Bus and route are required");
        }

        this.tripId = tripId;
        this.departureDate = departureDate;
        this.departureTime = departureTime;
        this.bus = bus;
        this.route = route;

        this.bookedSeats = new HashSet<>();
    }

    public String getTripId() {
        return tripId;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public Bus getBus() {
        return bus;
    }

    public Route getRoute() {
        return route;
    }

    public boolean isSeatAvailable(int seatNumber) {

        if (seatNumber <= 0 || seatNumber > bus.getCapacity()) {
            return false;
        }

        return !bookedSeats.contains(seatNumber);
    }

    public void reserveSeat(int seatNumber) {

        if (seatNumber <= 0 || seatNumber > bus.getCapacity()) {
            throw new IllegalArgumentException("Invalid seat number");
        }

        if (!bookedSeats.add(seatNumber)) {
            throw new IllegalStateException("Seat is already booked");
        }
    }

    public void releaseSeat(int seatNumber) {

        if (!bookedSeats.remove(seatNumber)) {
            throw new IllegalStateException("Seat is not currently booked");
        }
    }

    public int getAvailableSeats() {
        return bus.getCapacity() - bookedSeats.size();
    }

    public void displayTripDetails() {

        System.out.println("\n--- TRIP DETAILS ---");

        System.out.println("Trip ID: " + tripId);
        route.displayRoute();

        System.out.println("Bus: " + bus.getRegistrationNumber());
        System.out.println("Departure Date: " + departureDate);
        System.out.println("Departure Time: " + departureTime);

        System.out.println("Available Seats: " + getAvailableSeats());
    }
}
