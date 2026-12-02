
package busticket;

import java.time.LocalDate;

public class Booking {

    private final String bookingId;
    private final LocalDate bookingDate;

    private BookingStatus status;

    private final Passenger passenger;
    private final Trip trip;
    private final Ticket ticket;

    public Booking(String bookingId, Passenger passenger,
                   Trip trip, Ticket ticket) {

        if (bookingId == null || bookingId.isBlank()) {
            throw new IllegalArgumentException("Booking ID is required");
        }

        if (passenger == null || trip == null || ticket == null) {
            throw new IllegalArgumentException(
                "Passenger, trip and ticket are required");
        }

        if (ticket.getSeatNumber() > trip.getBus().getCapacity()) {
            throw new IllegalArgumentException("Seat exceeds bus capacity");
        }

        this.bookingId = bookingId;
        this.bookingDate = LocalDate.now();

        this.passenger = passenger;
        this.trip = trip;
        this.ticket = ticket;

        this.status = BookingStatus.PENDING;
    }

    public String getBookingId() {
        return bookingId;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Trip getTrip() {
        return trip;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void confirmBooking() {

        if (status != BookingStatus.PENDING) {
            throw new IllegalStateException(
                "Only pending bookings can be confirmed");
        }

        trip.reserveSeat(ticket.getSeatNumber());

        status = BookingStatus.CONFIRMED;

        System.out.println("Booking confirmed successfully!");
    }

    public void cancelBooking() {

        if (status == BookingStatus.CANCELLED) {
            throw new IllegalStateException(
                "Booking has already been cancelled");
        }

        if (status == BookingStatus.CONFIRMED) {
            trip.releaseSeat(ticket.getSeatNumber());
        }

        status = BookingStatus.CANCELLED;

        System.out.println("Booking cancelled successfully!");
    }

    public void displayBookingDetails() {

        System.out.println("\n===== BOOKING DETAILS =====");

        System.out.println("Booking ID: " + bookingId);
        System.out.println("Booking Date: " + bookingDate);

        passenger.displayDetails();
        trip.displayTripDetails();
        ticket.displayTicketDetails();

        System.out.println("Booking Status: " + status);
    }
}
