# Complete Code Explanation - Java OOP Project

## 📋 Table of Contents
1. [Project Overview](#project-overview)
2. [OOP Concepts Demonstrated](#oop-concepts-demonstrated)
3. [Class Structure & Relationships](#class-structure--relationships)
4. [Detailed Code Analysis](#detailed-code-analysis)
5. [How the Systems Work](#how-the-systems-work)
6. [Key Features & Interactions](#key-features--interactions)
7. [Running the Application](#running-the-application)

---

## 🎯 Project Overview

This project demonstrates **Object-Oriented Programming (OOP)** principles through two complete management systems:
- **Hotel Reservation System**
- **Hospital Management System**

Both systems share **reusable base classes**, showcasing the power of inheritance and code reuse.

---

## 🔧 OOP Concepts Demonstrated

### **1. Abstraction**
```java
// Abstract classes define common behavior but cannot be instantiated
public abstract class Person {
    public abstract void displayInfo(); // Must be implemented by subclasses
}

public abstract class Room implements Bookable {
    public abstract void displayInfo(); // Must be implemented by subclasses
}
```

### **2. Interface Implementation**
```java
// Bookable interface defines contract for booking operations
public interface Bookable {
    boolean book();      // Book the entity
    boolean release();    // Release/cancel booking
    boolean isAvailable(); // Check availability
}
```

### **3. Inheritance**
```java
// Hotel system inherits from base classes
public class HotelGuest extends Person { ... }
public class HotelRoom extends Room { ... }

// Hospital system inherits from base classes  
public class Patient extends Person { ... }
public class HospitalRoom extends Room { ... }
```

### **4. Method Overloading**
```java
// Multiple constructors with different parameters
public Person() { ... }
public Person(String name, String id, String contact) { ... }

// Multiple methods with same name, different signatures
public void displayInfo() { ... }
public void displayInfo(boolean showDetails) { ... }
```

### **5. Method Overriding**
```java
// Subclasses provide specific implementations
@Override
public void displayInfo() {
    // Hotel-specific display logic
    System.out.println("=== Hotel Guest Information ===");
    // ...
}
```

### **6. Encapsulation**
```java
// Private fields with public getters/setters
private final ArrayList<HotelGuest> guests;

// Controlled access to internal state
public boolean bookRoom(String roomNumber) {
    // Validation and business logic
}
```

---

## 🏗️ Class Structure & Relationships

```
Person (Abstract)
├── HotelGuest (Concrete)
└── Patient (Concrete)

Room (Abstract) implements Bookable
├── HotelRoom (Concrete)
└── HospitalRoom (Concrete)

BookingSystem (Concrete)
├── HotelReservationSystem (Concrete)
└── HospitalManagementSystem (Concrete)
```

---

## 📖 Detailed Code Analysis

### **Base Classes (Reusable)**

#### **Person.java** - Abstract Base Class
```java
public abstract class Person {
    protected String name;      // Common to all persons
    protected String id;         // Unique identifier
    protected String contact;     // Contact information
    
    // Abstract method - forces subclasses to implement
    public abstract void displayInfo();
    
    // Overloaded method - demonstrates method overloading
    public void displayInfo(boolean showDetails) {
        displayInfo(); // Calls abstract method
        if (showDetails) {
            System.out.println("Additional details can be shown here");
        }
    }
}
```
**Purpose:** Provides common structure for all person types while forcing specific implementations.

---

#### **Room.java** - Abstract Base Class
```java
public abstract class Room implements Bookable {
    protected String roomNumber;  // Unique room identifier
    protected boolean isAvailable; // Booking status
    protected double price;       // Cost per unit time
    protected String roomType;   // Room classification
    
    // Interface implementation
    @Override
    public boolean book() {
        if (isAvailable) {
            isAvailable = false;
            return true;  // Booking successful
        }
        return false; // Room already occupied
    }
    
    @Override
    public boolean release() {
        if (!isAvailable) {
            isAvailable = true;
            return true;  // Release successful
        }
        return false; // Room was already available
    }
    
    // Abstract method - forces subclasses to implement specific display
    public abstract void displayInfo();
}
```
**Purpose:** Provides common room functionality with booking capabilities while allowing specific implementations.

---

#### **BookingSystem.java** - Concrete Base Class
```java
public class BookingSystem {
    protected ArrayList<Room> rooms; // Using ArrayList as required
    protected String systemName;
    
    // Core operations
    public void addRoom(Room room) {
        rooms.add(room); // Dynamic collection management
    }
    
    public Room findRoom(String roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room; // Search functionality
            }
        }
        return null; // Not found
    }
    
    // Polymorphic behavior
    public void displayAvailableRooms() {
        for (Room room : rooms) {
            if (room.isAvailable()) { // Interface method call
                room.displayInfo(); // Abstract method call
                System.out.println("-------------------");
            }
        }
    }
}
```
**Purpose:** Manages collections of rooms using ArrayList and demonstrates polymorphic behavior.

---

### **Hotel System Classes**

#### **HotelGuest.java**
```java
public class HotelGuest extends Person {
    private String checkInDate;    // Hotel-specific fields
    private String checkOutDate;
    private String bookedRoom;
    private double totalBill;
    
    // Constructor with method overloading
    public HotelGuest(String name, String id, String contact, 
                    String checkInDate, String checkOutDate) {
        super(name, id, contact); // Call parent constructor
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        // Initialize other fields
    }
    
    @Override
    public void displayInfo() {
        // Specific implementation for hotel guests
        System.out.println("=== Hotel Guest Information ===");
        System.out.println("Name: " + name);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Total Bill: $" + totalBill);
    }
    
    // Hotel-specific business logic
    public void calculateBill(double roomPrice, int nights) {
        this.totalBill = roomPrice * nights;
    }
}
```

#### **HotelRoom.java**
```java
public class HotelRoom extends Room {
    private String amenities;    // Hotel-specific features
    private int bedCount;       // Room capacity
    private boolean hasWiFi;     // Modern amenities
    
    @Override
    public void displayInfo() {
        // Hotel-specific room display
        System.out.println("=== Hotel Room Information ===");
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Price: $" + price + " per night");
        System.out.println("Bed Count: " + bedCount);
        System.out.println("WiFi: " + (hasWiFi ? "Available" : "Not Available"));
    }
    
    // Hotel-specific business logic
    public boolean isSuitableForGuests(int guestCount) {
        return bedCount >= guestCount && isAvailable;
    }
}
```

#### **HotelReservationSystem.java**
```java
public class HotelReservationSystem extends BookingSystem {
    private final ArrayList<HotelGuest> guests; // Type-safe collection
    
    public boolean checkInGuest(String guestId, String roomNumber) {
        HotelGuest guest = findGuest(guestId);
        if (guest != null && guest.getBookedRoom().isEmpty()) {
            if (bookRoom(roomNumber)) { // Use inherited method
                guest.setBookedRoom(roomNumber);
                HotelRoom room = (HotelRoom) findRoom(roomNumber);
                if (room != null) {
                    guest.calculateBill(room.getPrice(), 1); // Business logic
                }
                return true;
            }
        }
        return false;
    }
    
    // Demonstrates polymorphism
    @Override
    public void displaySystemInfo() {
        System.out.println("=== " + systemName + " Information ===");
        // Hotel-specific statistics and display logic
    }
}
```

---

### **Hospital System Classes**

#### **Patient.java**
```java
public class Patient extends Person {
    private String medicalHistory;    // Hospital-specific data
    private String assignedDoctor;
    private String assignedRoom;
    private double medicalFees;
    
    @Override
    public void displayInfo() {
        // Hospital-specific patient display
        System.out.println("=== Patient Information ===");
        System.out.println("Name: " + name);
        System.out.println("Medical History: " + medicalHistory);
        System.out.println("Assigned Doctor: " + assignedDoctor);
        System.out.println("Medical Fees: $" + medicalFees);
    }
    
    // Hospital-specific operations
    public void admitPatient(String roomNumber, String doctorName, String admissionDate) {
        this.assignedRoom = roomNumber;
        this.assignedDoctor = doctorName;
        this.admissionDate = admissionDate;
    }
}
```

#### **HospitalRoom.java**
```java
public class HospitalRoom extends Room {
    private String department;       // Medical specialization
    private boolean hasEquipment;   // Medical facilities
    private int bedCount;          // Patient capacity
    private String roomCategory;    // ICU, General, Private
    
    @Override
    public void displayInfo() {
        // Hospital-specific room display
        System.out.println("=== Hospital Room Information ===");
        System.out.println("Department: " + department);
        System.out.println("Category: " + roomCategory);
        System.out.println("Medical Equipment: " + (hasEquipment ? "Available" : "Not Available"));
    }
    
    // Hospital-specific business logic
    public boolean isSuitableForPatient(String patientType) {
        return switch (patientType.toLowerCase()) {
            case "icu" -> roomCategory.equalsIgnoreCase("ICU") && hasEquipment && isAvailable;
            case "critical" -> (roomCategory.equalsIgnoreCase("ICU") || 
                               roomCategory.equalsIgnoreCase("Critical Care")) && hasEquipment && isAvailable;
            case "general" -> roomCategory.equalsIgnoreCase("General") && isAvailable;
            case "private" -> roomCategory.equalsIgnoreCase("Private") && isAvailable;
            default -> isAvailable;
        };
    }
}
```

#### **HospitalManagementSystem.java**
```java
public class HospitalManagementSystem extends BookingSystem {
    private final ArrayList<Patient> patients;
    
    public boolean admitPatient(String patientId, String roomNumber, 
                           String doctorName, String admissionDate) {
        Patient patient = findPatient(patientId);
        if (patient != null && !patient.isAdmitted()) {
            if (bookRoom(roomNumber)) {
                patient.admitPatient(roomNumber, doctorName, admissionDate);
                HospitalRoom room = (HospitalRoom) findRoom(roomNumber);
                if (room != null) {
                    patient.addMedicalFees(room.getPrice()); // Add room charges
                }
                return true;
            }
        }
        return false;
    }
    
    // Hospital-specific operations
    public void displayAvailableRoomsByDepartment(String department) {
        for (Room room : rooms) {
            if (room.isAvailable() && room instanceof HospitalRoom) {
                HospitalRoom hospitalRoom = (HospitalRoom) room;
                if (hospitalRoom.getDepartment().equalsIgnoreCase(department)) {
                    hospitalRoom.displayInfo(); // Polymorphic call
                }
            }
        }
    }
}
```

---

## 🎮 How the Systems Work

### **1. Application Startup**
```java
public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) { // Try-with-resources
        // Initialize systems
        hotelSystem = new HotelReservationSystem("Grand Hotel");
        hospitalSystem = new HospitalManagementSystem("City Hospital");
        
        // Load sample data
        hotelSystem.initializeHotel();
        hospitalSystem.initializeHospital();
        
        // Main menu loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput(scanner, "Enter your choice: ");
            
            // Modern switch expression
            switch (choice) {
                case 1 -> runHotelSystem(scanner);
                case 2 -> runHospitalSystem(scanner);
                case 3 -> displayProjectInfo();
                case 4 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    } // Scanner automatically closed
}
```

### **2. Data Flow**

#### **Hotel System Flow:**
1. **Initialization** → Load sample rooms and guests
2. **Menu Selection** → User chooses hotel operations
3. **Room Operations** → Book, check-in, check-out rooms
4. **Guest Management** → Add, display, bill guests
5. **Data Persistence** → ArrayList maintains state during runtime

#### **Hospital System Flow:**
1. **Initialization** → Load sample rooms and patients
2. **Menu Selection** → User chooses hospital operations
3. **Patient Operations** → Admit, discharge, assign doctors
4. **Room Management** → Department-based room allocation
5. **Medical Records** → Track patient history and fees

### **3. Object Interactions**

#### **Polymorphic Behavior:**
```java
// Same method call, different behavior based on object type
Room room = hotelSystem.findRoom("101");
room.displayInfo(); // Calls HotelRoom.displayInfo()

Room room = hospitalSystem.findRoom("ICU-001");
room.displayInfo(); // Calls HospitalRoom.displayInfo()
```

#### **Interface Usage:**
```java
// All rooms can be booked using interface methods
Room anyRoom = hotelSystem.findRoom("101");
if (anyRoom.book()) {          // Interface method
    System.out.println("Room booked!");
    if (anyRoom.release()) {   // Interface method
        System.out.println("Room released!");
    }
}
```

---

## ⭐ Key Features & Interactions

### **1. Dynamic Data Management**
- **ArrayList Usage**: All collections use `ArrayList<T>` for type safety
- **Runtime Flexibility**: Add/remove rooms, guests, patients dynamically
- **Memory Efficiency**: Objects stored in heap, referenced by collections

### **2. Menu-Driven Interface**
```java
// Hierarchical menu system
Main Menu → System Menu → Operation Menu → Input/Output

// Input validation
private static int getIntInput(Scanner scanner, String prompt) {
    System.out.print(prompt);
    while (!scanner.hasNextInt()) {
        System.out.println("Invalid input. Please enter a number.");
        scanner.next(); // Clear invalid input
    }
    return scanner.nextInt();
}
```

### **3. Business Logic Implementation**

#### **Hotel Business Rules:**
- Room availability checking before booking
- Guest bill calculation based on room price and nights
- Check-in/check-out validation
- Room suitability based on guest count

#### **Hospital Business Rules:**
- Patient admission validation
- Department-based room allocation
- Medical fee accumulation
- Doctor-patient assignment tracking

### **4. Error Handling & Validation**
```java
// Null checking
if (guest != null) { return false; }

// State validation
if (patient.isAdmitted()) { return false; }

// Input validation
while (!scanner.hasNextInt()) { /* handle invalid input */ }
```

---

## 🚀 Running the Application

### **Compilation:**
```bash
# Compile all Java files
javac *.java

# Or compile specific files
javac Main.java Person.java Room.java Bookable.java HotelGuest.java HotelRoom.java HotelReservationSystem.java Patient.java HospitalRoom.java HospitalManagementSystem.java
```

### **Execution:**
```bash
# Run the main application
java Main
```

### **Sample Session:**
```
=== OOP PROJECT MAIN MENU ===
1. Hotel Reservation System
2. Hospital Management System
3. Project Information
4. Exit
=============================
Enter your choice: 1

=== HOTEL RESERVATION SYSTEM ===
1. Display System Information
2. Display All Rooms
3. Display Available Rooms
4. Display All Guests
5. Check-in Guest
6. Check-out Guest
7. Book Room
8. Display Guest Bill
9. Back to Main Menu
===============================
Enter your choice: 2

=== All Hotel Rooms ===
=== Hotel Room Information ===
Room Number: 101
Type: Standard
Price: $100.0 per night
Bed Count: 1
Amenities: Basic Amenities
WiFi: Available
Status: Available
-------------------
```

### **Navigation Flow:**
1. **Main Menu** → Choose system (Hotel/Hospital)
2. **System Menu** → Choose operation (Display/Book/Manage)
3. **Operation** → Enter required data
4. **Result** → See output or confirmation
5. **Return** → Back to previous menu level

---

## 🎓 Educational Value

This project serves as an **excellent learning tool** for understanding:

### **Core OOP Principles:**
- **Abstraction**: Abstract classes hide implementation details
- **Encapsulation**: Private fields with controlled access
- **Inheritance**: Code reuse through class hierarchies
- **Polymorphism**: One interface, multiple implementations
- **Interfaces**: Contracts for consistent behavior

### **Java Language Features:**
- **Collections Framework**: ArrayList usage
- **Exception Handling**: Input validation
- **Modern Syntax**: Switch expressions, try-with-resources
- **Annotations**: @Override for compile-time checking
- **Generics**: Type-safe collections

### **Software Engineering:**
- **Modular Design**: Separation of concerns
- **Code Reusability**: Base classes for multiple systems
- **Maintainability**: Clear structure and documentation
- **Scalability**: Easy to extend with new features

---

## 📝 Summary

This project demonstrates **professional Java development** practices while maintaining simplicity suitable for educational purposes. The **dual-system approach** showcases how the same base classes can be reused for different domains, making it an ideal example for students learning OOP concepts.

The code is **fully functional**, **well-documented**, and **ready for extension** with additional features or systems.
