
package busticket;

public class Route {

    private final String routeId;
    private final String origin;
    private final String destination;
    private final double distance;

    public Route(String routeId, String origin,
                 String destination, double distance) {

        if (routeId == null || routeId.isBlank()) {
            throw new IllegalArgumentException("Route ID is required");
        }

        if (origin == null || origin.isBlank()
                || destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Locations are required");
        }

        if (origin.trim().equalsIgnoreCase(destination.trim())) {
            throw new IllegalArgumentException(
                "Origin and destination cannot be the same");
        }

        if (!Double.isFinite(distance) || distance <= 0) {
            throw new IllegalArgumentException(
                "Distance must be a positive number");
        }

        this.routeId = routeId;
        this.origin = origin.trim();
        this.destination = destination.trim();
        this.distance = distance;
    }

    public String getRouteId() {
        return routeId;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistance() {
        return distance;
    }

    public void displayRoute() {
        System.out.println("Route: " + origin + " to " + destination);
        System.out.println("Distance: " + distance + " km");
    }
}
