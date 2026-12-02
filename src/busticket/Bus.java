
package busticket;

public class Bus {

    private final String busId;
    private final String registrationNumber;
    private final int capacity;

    public Bus(String busId, String registrationNumber, int capacity) {

        if (busId == null || busId.isBlank()) {
            throw new IllegalArgumentException("Bus ID cannot be empty");
        }

        if (registrationNumber == null || registrationNumber.isBlank()) {
            throw new IllegalArgumentException("Registration cannot be empty");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.busId = busId;
        this.registrationNumber = registrationNumber.trim();
        this.capacity = capacity;
    }

    public String getBusId() {
        return busId;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void displayDetails() {
        System.out.println("Bus ID: " + busId);
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Capacity: " + capacity);
    }
}
