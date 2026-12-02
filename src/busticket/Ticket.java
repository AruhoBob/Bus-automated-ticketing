
package busticket;

public abstract class Ticket {

    private final String ticketId;
    private final int seatNumber;
    private final double baseFare;

    public Ticket(String ticketId, int seatNumber, double baseFare) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException("Ticket ID is required");
        }

        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Invalid seat number");
        }

        if (!Double.isFinite(baseFare) || baseFare <= 0) {
            throw new IllegalArgumentException("Fare must be positive");
        }

        this.ticketId = ticketId;
        this.seatNumber = seatNumber;
        this.baseFare = baseFare;
    }

    public String getTicketId() {
        return ticketId;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public abstract double calculatePrice();

    public void displayTicketDetails() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Ticket Price: " + calculatePrice());
    }
}
