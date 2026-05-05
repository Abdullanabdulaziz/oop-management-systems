import java.util.ArrayList;

/**
 * HospitalManagementSystem extending BookingSystem
 * Demonstrates inheritance and method overriding
 */
public class HospitalManagementSystem extends BookingSystem {
    private final ArrayList<Patient> patients;
    
    // Default constructor
    public HospitalManagementSystem() {
        super("Hospital Management System");
        this.patients = new ArrayList<>();
    }
    
    // Parameterized constructor - method overloading
    public HospitalManagementSystem(String hospitalName) {
        super(hospitalName);
        this.patients = new ArrayList<>();
    }
    
    // Add a patient to the system
    public void addPatient(Patient patient) {
        patients.add(patient);
    }
    
    // Find a patient by ID
    public Patient findPatient(String patientId) {
        for (Patient patient : patients) {
            if (patient.getId().equals(patientId)) {
                return patient;
            }
        }
        return null;
    }
    
    // Admit a patient
    public boolean admitPatient(String patientId, String roomNumber, String doctorName, String admissionDate) {
        Patient patient = findPatient(patientId);
        if (patient != null && !patient.isAdmitted()) {
            if (bookRoom(roomNumber)) {
                patient.admitPatient(roomNumber, doctorName, admissionDate);
                HospitalRoom room = (HospitalRoom) findRoom(roomNumber);
                if (room != null) {
                    // Add room charges (simplified - assuming 1 day)
                    patient.addMedicalFees(room.getPrice());
                }
                return true;
            }
        }
        return false;
    }
    
    // Discharge a patient
    public boolean dischargePatient(String patientId, String dischargeDate) {
        Patient patient = findPatient(patientId);
        if (patient != null && patient.isAdmitted()) {
            releaseRoom(patient.getAssignedRoom());
            patient.dischargePatient(dischargeDate);
            return true;
        }
        return false;
    }
    
    // Display all patients
    public void displayAllPatients() {
        System.out.println("=== All Hospital Patients ===");
        for (Patient patient : patients) {
            patient.displayInfo();
            System.out.println("-------------------");
        }
    }
    
    // Display patient medical history
    public void displayPatientMedicalHistory(String patientId) {
        Patient patient = findPatient(patientId);
        if (patient != null) {
            System.out.println("=== Medical History for " + patient.getName() + " ===");
            System.out.println("Patient ID: " + patient.getId());
            System.out.println("Medical History: " + patient.getMedicalHistory());
            System.out.println("Assigned Doctor: " + patient.getAssignedDoctor());
            System.out.println("Current Status: " + (patient.isAdmitted() ? "Admitted" : "Outpatient"));
            System.out.println("Total Medical Fees: $" + patient.getMedicalFees());
        } else {
            System.out.println("Patient not found.");
        }
    }
    
    // Assign doctor to patient
    public boolean assignDoctorToPatient(String patientId, String doctorName) {
        Patient patient = findPatient(patientId);
        if (patient != null) {
            patient.setAssignedDoctor(doctorName);
            return true;
        }
        return false;
    }
    
    // Search for available rooms by department
    public void displayAvailableRoomsByDepartment(String department) {
        System.out.println("=== Available Rooms in " + department + " Department ===");
        boolean found = false;
        for (Room room : rooms) {
            if (room.isAvailable() && room instanceof HospitalRoom) {
                HospitalRoom hospitalRoom = (HospitalRoom) room;
                if (hospitalRoom.getDepartment().equalsIgnoreCase(department)) {
                    hospitalRoom.displayInfo();
                    System.out.println("-------------------");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No available rooms found in " + department + " department.");
        }
    }
    
    // Override displaySystemInfo method - method overriding
    @Override
    public void displaySystemInfo() {
        System.out.println("=== " + systemName + " Information ===");
        System.out.println("Total Rooms: " + rooms.size());
        System.out.println("Total Patients: " + patients.size());
        
        int availableRooms = 0;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms++;
            }
        }
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Occupied Rooms: " + (rooms.size() - availableRooms));
        
        int admittedPatients = 0;
        for (Patient patient : patients) {
            if (patient.isAdmitted()) {
                admittedPatients++;
            }
        }
        System.out.println("Admitted Patients: " + admittedPatients);
        System.out.println("Outpatients: " + (patients.size() - admittedPatients));
    }
    
    // Initialize hospital with sample rooms
    public void initializeHospital() {
        addRoom(new HospitalRoom("ICU-001", 500.0, "Emergency", true, 1, "ICU"));
        addRoom(new HospitalRoom("ICU-002", 500.0, "Emergency", true, 1, "ICU"));
        addRoom(new HospitalRoom("GEN-101", 200.0, "General", false, 2, "General"));
        addRoom(new HospitalRoom("GEN-102", 200.0, "General", false, 2, "General"));
        addRoom(new HospitalRoom("PRI-201", 350.0, "Surgery", true, 1, "Private"));
        addRoom(new HospitalRoom("PRI-202", 350.0, "Surgery", true, 1, "Private"));
        System.out.println("Hospital initialized with sample rooms.");
    }
    
    // Initialize with sample patients
    public void initializeSamplePatients() {
        addPatient(new Patient("Alice Johnson", "P001", "555-0201", "Hypertension, Diabetes"));
        addPatient(new Patient("Bob Wilson", "P002", "555-0202", "Asthma, Allergies"));
        addPatient(new Patient("Carol Davis", "P003", "555-0203", "Heart Condition"));
        System.out.println("Sample patients added to the system.");
    }
}
