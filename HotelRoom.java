/**
 * HotelRoom class extending Room
 * Demonstrates inheritance and method overriding
 */
public class HotelRoom extends Room {
    private String amenities;
    private int bedCount;
    private boolean hasWiFi;
    
    // Default constructor
    public HotelRoom() {
        super();
        this.amenities = "Basic";
        this.bedCount = 1;
        this.hasWiFi = false;
    }
    
    // Parameterized constructor - method overloading
    public HotelRoom(String roomNumber, double price, String roomType, String amenities, int bedCount) {
        super(roomNumber, price, roomType);
        this.amenities = amenities;
        this.bedCount = bedCount;
        this.hasWiFi = true; // Most hotel rooms have WiFi
    }
    
    // Getters and setters
    public String getAmenities() {
        return amenities;
    }
    
    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }
    
    public int getBedCount() {
        return bedCount;
    }
    
    public void setBedCount(int bedCount) {
        this.bedCount = bedCount;
    }
    
    public boolean isHasWiFi() {
        return hasWiFi;
    }
    
    public void setHasWiFi(boolean hasWiFi) {
        this.hasWiFi = hasWiFi;
    }
    
    // Override displayInfo method - implements abstract method from Room
    @Override
    public void displayInfo() {
        System.out.println("=== Hotel Room Information ===");
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Type: " + roomType);
        System.out.println("Price: $" + price + " per night");
        System.out.println("Bed Count: " + bedCount);
        System.out.println("Amenities: " + amenities);
        System.out.println("WiFi: " + (hasWiFi ? "Available" : "Not Available"));
        System.out.println("Status: " + (isAvailable ? "Available" : "Occupied"));
    }
    
    // Overloaded method to show detailed room features
    public void displayRoomFeatures() {
        System.out.println("=== Room Features for " + roomNumber + " ===");
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + bedCount);
        System.out.println("Special Amenities: " + amenities);
        System.out.println("Connectivity: " + (hasWiFi ? "WiFi Available" : "No WiFi"));
        System.out.println("Rate: $" + price + "/night");
    }
    
    // Method to check if room is suitable for guests
    public boolean isSuitableForGuests(int guestCount) {
        return bedCount >= guestCount && isAvailable;
    }
}
