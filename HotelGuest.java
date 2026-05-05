/**
 * HotelGuest class extending Person
 * Demonstrates inheritance and method overriding
 */
public class HotelGuest extends Person {
    private String checkInDate;
    private String checkOutDate;
    private String bookedRoom;
    private double totalBill;
    
    // Default constructor
    public HotelGuest() {
        super();
        this.checkInDate = "";
        this.checkOutDate = "";
        this.bookedRoom = "";
        this.totalBill = 0.0;
    }
    
    // Parameterized constructor - method overloading
    public HotelGuest(String name, String id, String contact, String checkInDate, String checkOutDate) {
        super(name, id, contact);
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.bookedRoom = "";
        this.totalBill = 0.0;
    }
    
    // Getters and setters
    public String getCheckInDate() {
        return checkInDate;
    }
    
    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }
    
    public String getCheckOutDate() {
        return checkOutDate;
    }
    
    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    
    public String getBookedRoom() {
        return bookedRoom;
    }
    
    public void setBookedRoom(String bookedRoom) {
        this.bookedRoom = bookedRoom;
    }
    
    public double getTotalBill() {
        return totalBill;
    }
    
    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }
    
    // Override displayInfo method - implements abstract method from Person
    @Override
    public void displayInfo() {
        System.out.println("=== Hotel Guest Information ===");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Contact: " + contact);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Booked Room: " + (bookedRoom.isEmpty() ? "None" : bookedRoom));
        System.out.println("Total Bill: $" + totalBill);
    }
    
    // Overloaded method for guest status
    public void displayGuestStatus() {
        System.out.println("Guest: " + name + " - Status: " + 
            (bookedRoom.isEmpty() ? "Not Checked In" : "Checked In"));
    }
    
    // Calculate bill based on room price and nights
    public void calculateBill(double roomPrice, int nights) {
        this.totalBill = roomPrice * nights;
    }
}
