/**
 * HospitalRoom class extending Room
 * Demonstrates inheritance and method overriding
 */
public class HospitalRoom extends Room {
    private String department;
    private boolean hasEquipment;
    private int bedCount;
    private String roomCategory; // ICU, General, Private, etc.
    
    // Default constructor
    public HospitalRoom() {
        super();
        this.department = "General";
        this.hasEquipment = false;
        this.bedCount = 1;
        this.roomCategory = "General";
    }
    
    // Parameterized constructor - method overloading
    public HospitalRoom(String roomNumber, double price, String department, boolean hasEquipment, int bedCount, String roomCategory) {
        super(roomNumber, price, roomCategory);
        this.department = department;
        this.hasEquipment = hasEquipment;
        this.bedCount = bedCount;
        this.roomCategory = roomCategory;
    }
    
    // Getters and setters
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public boolean isHasEquipment() {
        return hasEquipment;
    }
    
    public void setHasEquipment(boolean hasEquipment) {
        this.hasEquipment = hasEquipment;
    }
    
    public int getBedCount() {
        return bedCount;
    }
    
    public void setBedCount(int bedCount) {
        this.bedCount = bedCount;
    }
    
    public String getRoomCategory() {
        return roomCategory;
    }
    
    public void setRoomCategory(String roomCategory) {
        this.roomCategory = roomCategory;
    }
    
    // Override displayInfo method - implements abstract method from Room
    @Override
    public void displayInfo() {
        System.out.println("=== Hospital Room Information ===");
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Department: " + department);
        System.out.println("Category: " + roomCategory);
        System.out.println("Bed Count: " + bedCount);
        System.out.println("Medical Equipment: " + (hasEquipment ? "Available" : "Not Available"));
        System.out.println("Daily Rate: $" + price);
        System.out.println("Status: " + (isAvailable ? "Available" : "Occupied"));
    }
    
    // Overloaded method to show medical facilities
    public void displayMedicalFacilities() {
        System.out.println("=== Medical Facilities for Room " + roomNumber + " ===");
        System.out.println("Department: " + department);
        System.out.println("Room Category: " + roomCategory);
        System.out.println("Available Beds: " + bedCount);
        System.out.println("Equipment Status: " + (hasEquipment ? "Fully Equipped" : "Basic Setup"));
        System.out.println("Daily Charge: $" + price);
    }
    
    // Method to check if room is suitable for patient type
    public boolean isSuitableForPatient(String patientType) {
        return switch (patientType.toLowerCase()) {
            case "icu" -> roomCategory.equalsIgnoreCase("ICU") && hasEquipment && isAvailable;
            case "critical" -> (roomCategory.equalsIgnoreCase("ICU") || roomCategory.equalsIgnoreCase("Critical Care")) && hasEquipment && isAvailable;
            case "general" -> roomCategory.equalsIgnoreCase("General") && isAvailable;
            case "private" -> roomCategory.equalsIgnoreCase("Private") && isAvailable;
            default -> isAvailable;
        };
    }
    
    // Method to get room priority for allocation
    public int getPriorityLevel() {
        if (roomCategory.equalsIgnoreCase("ICU")) return 1;
        if (roomCategory.equalsIgnoreCase("Critical Care")) return 2;
        if (roomCategory.equalsIgnoreCase("Private")) return 3;
        if (roomCategory.equalsIgnoreCase("General")) return 4;
        return 5;
    }
}
