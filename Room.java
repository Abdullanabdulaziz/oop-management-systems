/**
 * Abstract base class for all types of rooms/spaces
 * Can be used for hotel rooms or hospital rooms
 * Implements Bookable interface for booking operations
 */
public abstract class Room implements Bookable {
    protected String roomNumber;
    protected boolean isAvailable;
    protected double price;
    protected String roomType;
    
    // Default constructor
    public Room() {
        this.roomNumber = "";
        this.isAvailable = true;
        this.price = 0.0;
        this.roomType = "Standard";
    }
    
    // Parameterized constructor - method overloading
    public Room(String roomNumber, double price, String roomType) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.roomType = roomType;
        this.isAvailable = true;
    }
    
    // Getters and setters
    public String getRoomNumber() {
        return roomNumber;
    }
    
    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    @Override
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getRoomType() {
        return roomType;
    }
    
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
    
    // Book the room - implements Bookable interface
    @Override
    public boolean book() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }
    
    // Release the room - implements Bookable interface
    @Override
    public boolean release() {
        if (!isAvailable) {
            isAvailable = true;
            return true;
        }
        return false;
    }
    
        
    // Legacy method for backward compatibility
    public boolean bookRoom() {
        return book();
    }
    
    // Legacy method for backward compatibility
    public boolean releaseRoom() {
        return release();
    }
    
    // Abstract method for displaying room information - must be implemented by subclasses
    public abstract void displayInfo();
    
    // Overloaded method with details
    public void displayInfo(boolean showPrice) {
        displayInfo();
        if (!showPrice) {
            System.out.println("Price information hidden");
        }
    }
}
