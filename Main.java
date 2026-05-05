import java.util.Scanner;

/**
 * Main class for the OOP Project
 * Demonstrates menu-driven interface using Scanner
 * Provides access to both Hotel Reservation and Hospital Management systems
 */
public class Main {
    private static HotelReservationSystem hotelSystem;
    private static HospitalManagementSystem hospitalSystem;
    
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Initialize systems
            hotelSystem = new HotelReservationSystem("Grand Hotel");
            hospitalSystem = new HospitalManagementSystem("City Hospital");
            
            // Initialize with sample data
            hotelSystem.initializeHotel();
            hotelSystem.initializeSampleGuests();
            hospitalSystem.initializeHospital();
            hospitalSystem.initializeSamplePatients();
            
            // Main program loop
            boolean running = true;
            while (running) {
                displayMainMenu();
                int choice = getIntInput(scanner, "Enter your choice: ");
                
                switch (choice) {
                    case 1 -> runHotelSystem(scanner);
                    case 2 -> runHospitalSystem(scanner);
                    case 3 -> displayProjectInfo();
                    case 4 -> {
                        running = false;
                        System.out.println("Thank you for using the OOP Project Systems!");
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }
    
    // Display main menu
    private static void displayMainMenu() {
        System.out.println("\n=== OOP PROJECT MAIN MENU ===");
        System.out.println("1. Hotel Reservation System");
        System.out.println("2. Hospital Management System");
        System.out.println("3. Project Information");
        System.out.println("4. Exit");
        System.out.println("============================");
    }
    
    // Run Hotel Reservation System
    private static void runHotelSystem(Scanner scanner) {
        boolean running = true;
        while (running) {
            displayHotelMenu();
            int choice = getIntInput(scanner, "Enter your choice: ");
            
            switch (choice) {
                case 1 -> hotelSystem.displaySystemInfo();
                case 2 -> hotelSystem.displayAllRooms();
                case 3 -> hotelSystem.displayAvailableRooms();
                case 4 -> hotelSystem.displayAllGuests();
                case 5 -> checkInGuest(scanner);
                case 6 -> checkOutGuest(scanner);
                case 7 -> bookRoom(scanner);
                case 8 -> displayGuestBill(scanner);
                case 9 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    // Run Hospital Management System
    private static void runHospitalSystem(Scanner scanner) {
        boolean running = true;
        while (running) {
            displayHospitalMenu();
            int choice = getIntInput(scanner, "Enter your choice: ");
            
            switch (choice) {
                case 1 -> hospitalSystem.displaySystemInfo();
                case 2 -> hospitalSystem.displayAllRooms();
                case 3 -> hospitalSystem.displayAvailableRooms();
                case 4 -> hospitalSystem.displayAllPatients();
                case 5 -> admitPatient(scanner);
                case 6 -> dischargePatient(scanner);
                case 7 -> displayPatientMedicalHistory(scanner);
                case 8 -> assignDoctorToPatient(scanner);
                case 9 -> {
                    String dept = getStringInput(scanner, "Enter department name: ");
                    hospitalSystem.displayAvailableRoomsByDepartment(dept);
                }
                case 10 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    // Display Hotel menu
    private static void displayHotelMenu() {
        System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
        System.out.println("1. Display System Information");
        System.out.println("2. Display All Rooms");
        System.out.println("3. Display Available Rooms");
        System.out.println("4. Display All Guests");
        System.out.println("5. Check-in Guest");
        System.out.println("6. Check-out Guest");
        System.out.println("7. Book Room");
        System.out.println("8. Display Guest Bill");
        System.out.println("9. Back to Main Menu");
        System.out.println("===============================");
    }
    
    // Display Hospital menu
    private static void displayHospitalMenu() {
        System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
        System.out.println("1. Display System Information");
        System.out.println("2. Display All Rooms");
        System.out.println("3. Display Available Rooms");
        System.out.println("4. Display All Patients");
        System.out.println("5. Admit Patient");
        System.out.println("6. Discharge Patient");
        System.out.println("7. Display Patient Medical History");
        System.out.println("8. Assign Doctor to Patient");
        System.out.println("9. Display Available Rooms by Department");
        System.out.println("10. Back to Main Menu");
        System.out.println("==================================");
    }
    
    // Hotel system operations
    private static void checkInGuest(Scanner scanner) {
        String guestId = getStringInput(scanner, "Enter guest ID: ");
        String roomNumber = getStringInput(scanner, "Enter room number: ");
        
        if (hotelSystem.checkInGuest(guestId, roomNumber)) {
            System.out.println("Guest checked in successfully!");
        } else {
            System.out.println("Check-in failed. Guest not found or room not available.");
        }
    }
    
    private static void checkOutGuest(Scanner scanner) {
        String guestId = getStringInput(scanner, "Enter guest ID: ");
        
        if (hotelSystem.checkOutGuest(guestId)) {
            System.out.println("Guest checked out successfully!");
        } else {
            System.out.println("Check-out failed. Guest not found.");
        }
    }
    
    private static void bookRoom(Scanner scanner) {
        String roomNumber = getStringInput(scanner, "Enter room number to book: ");
        
        if (hotelSystem.bookRoom(roomNumber)) {
            System.out.println("Room booked successfully!");
        } else {
            System.out.println("Booking failed. Room not available.");
        }
    }
    
    private static void displayGuestBill(Scanner scanner) {
        String guestId = getStringInput(scanner, "Enter guest ID: ");
        hotelSystem.displayGuestBill(guestId);
    }
    
    // Hospital system operations
    private static void admitPatient(Scanner scanner) {
        String patientId = getStringInput(scanner, "Enter patient ID: ");
        String roomNumber = getStringInput(scanner, "Enter room number: ");
        String doctorName = getStringInput(scanner, "Enter doctor name: ");
        String admissionDate = getStringInput(scanner, "Enter admission date (YYYY-MM-DD): ");
        
        if (hospitalSystem.admitPatient(patientId, roomNumber, doctorName, admissionDate)) {
            System.out.println("Patient admitted successfully!");
        } else {
            System.out.println("Admission failed. Patient not found or room not available.");
        }
    }
    
    private static void dischargePatient(Scanner scanner) {
        String patientId = getStringInput(scanner, "Enter patient ID: ");
        String dischargeDate = getStringInput(scanner, "Enter discharge date (YYYY-MM-DD): ");
        
        if (hospitalSystem.dischargePatient(patientId, dischargeDate)) {
            System.out.println("Patient discharged successfully!");
        } else {
            System.out.println("Discharge failed. Patient not found.");
        }
    }
    
    private static void displayPatientMedicalHistory(Scanner scanner) {
        String patientId = getStringInput(scanner, "Enter patient ID: ");
        hospitalSystem.displayPatientMedicalHistory(patientId);
    }
    
    private static void assignDoctorToPatient(Scanner scanner) {
        String patientId = getStringInput(scanner, "Enter patient ID: ");
        String doctorName = getStringInput(scanner, "Enter doctor name: ");
        
        if (hospitalSystem.assignDoctorToPatient(patientId, doctorName)) {
            System.out.println("Doctor assigned successfully!");
        } else {
            System.out.println("Assignment failed. Patient not found.");
        }
    }
    
    // Display project information
    private static void displayProjectInfo() {
        System.out.println("\n=== OOP PROJECT INFORMATION ===");
        System.out.println("Project Title: Object-Oriented Programming Project");
        System.out.println("Systems Implemented:");
        System.out.println("1. Hotel Reservation System");
        System.out.println("2. Hospital Management System");
        System.out.println("\nKey Features:");
        System.out.println("- Inheritance and Polymorphism");
        System.out.println("- Method Overloading and Overriding");
        System.out.println("- ArrayList for data management");
        System.out.println("- Encapsulation and Abstraction");
        System.out.println("- Menu-driven interface with Scanner");
        System.out.println("\nClasses Created:");
        System.out.println("Base Classes: Person, Room, BookingSystem");
        System.out.println("Hotel System: HotelGuest, HotelRoom, HotelReservationSystem");
        System.out.println("Hospital System: Patient, HospitalRoom, HospitalManagementSystem");
        System.out.println("Main: Main class with menu system");
        System.out.println("\nTotal Classes: 10 (exceeds minimum requirement of 6)");
        System.out.println("===============================");
    }
    
    // Helper methods for input
    private static int getIntInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            System.out.print(prompt);
            scanner.next(); // clear invalid input
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }
    
    private static String getStringInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
