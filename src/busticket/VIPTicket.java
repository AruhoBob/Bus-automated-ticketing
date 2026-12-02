
package busticket;

public class VIPTicket extends Ticket {

    private final double vipSurcharge;

    public VIPTicket(String ticketId,
                     int seatNumber,
                     double baseFare,
                     double vipSurcharge) {

        super(ticketId, seatNumber, baseFare);

        if (!Double.isFinite(vipSurcharge) || vipSurcharge < 0) {
            throw new IllegalArgumentException(
                "VIP surcharge cannot be negative");
        }

        this.vipSurcharge = vipSurcharge;
    }

    public double getVipSurcharge() {
        return vipSurcharge;
    }

    @Override
    public double calculatePrice() {

        return getBaseFare() + vipSurcharge;
    }
}
