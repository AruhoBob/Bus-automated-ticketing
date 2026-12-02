
package busticket;

public class StandardTicket extends Ticket {

    public StandardTicket(String ticketId,
                          int seatNumber,
                          double baseFare) {

        super(ticketId, seatNumber, baseFare);
    }

    @Override
    public double calculatePrice() {

        return getBaseFare();
    }
}
