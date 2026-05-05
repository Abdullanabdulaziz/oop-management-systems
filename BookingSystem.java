import java.util.ArrayList;

/**
 * Base class for booking systems
 * Manages rooms and bookings using ArrayList
 */
public class BookingSystem {
    protected ArrayList<Room> rooms;
    protected String systemName;
    
    // Default constructor
    public BookingSystem() {
        this.rooms = new ArrayList<>();
        this.systemName = "Generic Booking System";
    }
    
    // Parameterized constructor - method overloading
    public BookingSystem(String systemName) {
        this.rooms = new ArrayList<>();
        this.systemName = systemName;
    }
    
    // Add a room to the system
    public void addRoom(Room room) {
        rooms.add(room);
    }
    
    // Find a room by number
    public Room findRoom(String roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }
    
    // Display available rooms
    public void displayAvailableRooms() {
        System.out.println("=== Available Rooms in " + systemName + " ===");
        boolean found = false;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                room.displayInfo();
                System.out.println("-------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available rooms found.");
        }
    }
    
    // Display all rooms
    public void displayAllRooms() {
        System.out.println("=== All Rooms in " + systemName + " ===");
        for (Room room : rooms) {
            room.displayInfo();
            System.out.println("-------------------");
        }
    }
    
    // Book a room
    public boolean bookRoom(String roomNumber) {
        Room room = findRoom(roomNumber);
        if (room != null) {
            return room.bookRoom();
        }
        return false;
    }
    
    // Release a room
    public boolean releaseRoom(String roomNumber) {
        Room room = findRoom(roomNumber);
        if (room != null) {
            return room.releaseRoom();
        }
        return false;
    }
    
    // Get system name
    public String getSystemName() {
        return systemName;
    }
    
    // Set system name
    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }
    
    // Display system info - will be overridden
    public void displaySystemInfo() {
        System.out.println("System: " + systemName);
        System.out.println("Total Rooms: " + rooms.size());
        int availableCount = 0;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableCount++;
            }
        }
        System.out.println("Available Rooms: " + availableCount);
        System.out.println("Occupied Rooms: " + (rooms.size() - availableCount));
    }
}
