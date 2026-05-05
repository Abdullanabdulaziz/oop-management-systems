# OOP Project - Hotel & Hospital Management Systems

## Project Overview
This project demonstrates Object-Oriented Programming concepts by implementing two management systems using reusable base classes:
- **Hotel Reservation System**
- **Hospital Management System**

## Requirements Met
✅ **Minimum 6 classes** - Project contains 10 classes  
✅ **Inheritance with logical relationships** - Both systems extend base classes  
✅ **Method overloading and overriding** - Implemented throughout  
✅ **ArrayList usage** - Used for managing rooms, guests, and patients  
✅ **Scanner input with menu system** - Interactive console interface  
✅ **Java conventions with comments** - Properly documented code  

## Class Structure

### Base Classes (Reusable)
1. **Person** - Base class for all persons
2. **Room** - Base class for all types of rooms/spaces  
3. **BookingSystem** - Base class for managing bookings

### Hotel System Classes
4. **HotelGuest** - Extends Person, represents hotel guests
5. **HotelRoom** - Extends Room, represents hotel rooms
6. **HotelReservationSystem** - Extends BookingSystem, manages hotel operations

### Hospital System Classes
7. **Patient** - Extends Person, represents hospital patients
8. **HospitalRoom** - Extends Room, represents hospital rooms
9. **HospitalManagementSystem** - Extends BookingSystem, manages hospital operations

### Main Class
10. **Main** - Entry point with menu-driven interface

## Key OOP Concepts Demonstrated

### Inheritance
- `HotelGuest` and `Patient` extend `Person`
- `HotelRoom` and `HospitalRoom` extend `Room`
- `HotelReservationSystem` and `HospitalManagementSystem` extend `BookingSystem`

### Method Overloading
- Multiple constructors with different parameters
- `displayInfo()` methods with different signatures
- `displayInfo(boolean showDetails)` overloaded methods

### Method Overriding
- `displayInfo()` methods overridden in subclasses
- `displaySystemInfo()` overridden in system classes
- Polymorphic behavior through base class references

### Encapsulation
- Private fields with public getters/setters
- Controlled access to internal state
- Data hiding and abstraction

### ArrayList Usage
- `ArrayList<Room>` for managing rooms
- `ArrayList<HotelGuest>` for hotel guests
- `ArrayList<Patient>` for hospital patients

## How to Run

1. Compile all Java files:
```bash
javac *.java
```

2. Run the main program:
```bash
java Main
```

3. Follow the menu prompts to navigate between systems

## System Features

### Hotel Reservation System
- Room booking and management
- Guest check-in/check-out
- Bill calculation
- Available room search
- Guest information management

### Hospital Management System  
- Patient admission/discharge
- Doctor assignment
- Medical history tracking
- Department-based room search
- Patient fee management

## Sample Data
The systems initialize with sample data for testing:
- Hotel: 4 sample rooms, 2 sample guests
- Hospital: 6 sample rooms, 3 sample patients

## Project Benefits
- **Code Reusability**: Base classes used by both systems
- **Maintainability**: Clear separation of concerns
- **Extensibility**: Easy to add new features or systems
- **Scalability**: ArrayList allows dynamic growth
- **User-Friendly**: Interactive menu system
