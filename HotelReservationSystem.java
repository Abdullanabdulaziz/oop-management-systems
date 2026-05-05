import java.util.ArrayList;

/**
 * HotelReservationSystem extending BookingSystem
 * Demonstrates inheritance and method overriding
 */
public class HotelReservationSystem extends BookingSystem {
    private final ArrayList<HotelGuest> guests;
    
    // Default constructor
    public HotelReservationSystem() {
        super("Hotel Reservation System");
        this.guests = new ArrayList<>();
    }
    
    // Parameterized constructor - method overloading
    public HotelReservationSystem(String hotelName) {
        super(hotelName);
        this.guests = new ArrayList<>();
    }
    
    // Add a guest to the system
    public void addGuest(HotelGuest guest) {
        guests.add(guest);
    }
    
    // Find a guest by ID
    public HotelGuest findGuest(String guestId) {
        for (HotelGuest guest : guests) {
            if (guest.getId().equals(guestId)) {
                return guest;
            }
        }
        return null;
    }
    
    // Check-in a guest
    public boolean checkInGuest(String guestId, String roomNumber) {
        HotelGuest guest = findGuest(guestId);
        if (guest != null && guest.getBookedRoom().isEmpty()) {
            if (bookRoom(roomNumber)) {
                guest.setBookedRoom(roomNumber);
                HotelRoom room = (HotelRoom) findRoom(roomNumber);
                if (room != null) {
                    // Calculate bill (simplified - assuming 1 night)
                    guest.calculateBill(room.getPrice(), 1);
                }
                return true;
            }
        }
        return false;
    }
    
    // Check-out a guest
    public boolean checkOutGuest(String guestId) {
        HotelGuest guest = findGuest(guestId);
        if (guest != null && !guest.getBookedRoom().isEmpty()) {
            releaseRoom(guest.getBookedRoom());
            guest.setBookedRoom("");
            guest.setTotalBill(0.0);
            return true;
        }
        return false;
    }
    
    // Display all guests
    public void displayAllGuests() {
        System.out.println("=== All Hotel Guests ===");
        for (HotelGuest guest : guests) {
            guest.displayInfo();
            System.out.println("-------------------");
        }
    }
    
    // Display guest bill
    public void displayGuestBill(String guestId) {
        HotelGuest guest = findGuest(guestId);
        if (guest != null) {
            System.out.println("=== Bill for " + guest.getName() + " ===");
            System.out.println("Room: " + guest.getBookedRoom());
            System.out.println("Total Amount: $" + guest.getTotalBill());
        } else {
            System.out.println("Guest not found.");
        }
    }
    
    // Override displaySystemInfo method - method overriding
    @Override
    public void displaySystemInfo() {
        System.out.println("=== " + systemName + " Information ===");
        System.out.println("Total Rooms: " + rooms.size());
        System.out.println("Total Guests: " + guests.size());
        
        int availableRooms = 0;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms++;
            }
        }
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Occupied Rooms: " + (rooms.size() - availableRooms));
        
        int checkedInGuests = 0;
        for (HotelGuest guest : guests) {
            if (!guest.getBookedRoom().isEmpty()) {
                checkedInGuests++;
            }
        }
        System.out.println("Checked-in Guests: " + checkedInGuests);
    }
    
    // Initialize hotel with sample rooms
    public void initializeHotel() {
        addRoom(new HotelRoom("101", 100.0, "Standard", "Basic Amenities", 1));
        addRoom(new HotelRoom("102", 150.0, "Deluxe", "Premium Amenities", 2));
        addRoom(new HotelRoom("201", 200.0, "Suite", "Luxury Amenities", 2));
        addRoom(new HotelRoom("202", 250.0, "Presidential Suite", "VIP Amenities", 3));
        System.out.println("Hotel initialized with sample rooms.");
    }
    
    // Initialize with sample guests
    public void initializeSampleGuests() {
        addGuest(new HotelGuest("John Doe", "G001", "555-0101", "2024-01-01", "2024-01-03"));
        addGuest(new HotelGuest("Jane Smith", "G002", "555-0102", "2024-01-02", "2024-01-04"));
        System.out.println("Sample guests added to the system.");
    }
}
