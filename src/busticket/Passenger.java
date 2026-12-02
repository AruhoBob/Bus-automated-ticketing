
package busticket;
//first demonstration of encapsulation.
public class Passenger {

    private final String passengerId;
    private String fullName;
    private String phoneNumber;

    public Passenger(String passengerId, String fullName,
                     String phoneNumber) {

        if (passengerId == null || passengerId.isBlank()) {
            throw new IllegalArgumentException("Passenger ID cannot be empty");
        }

        this.passengerId = passengerId;
        setFullName(fullName);
        setPhoneNumber(phoneNumber);
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.fullName = fullName.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be empty");
        }

        this.phoneNumber = phoneNumber.trim();
    }

    public void displayDetails() {
        System.out.println("Passenger ID: " + passengerId);
        System.out.println("Name: " + fullName);
        System.out.println("Phone: " + phoneNumber);
    }
}
