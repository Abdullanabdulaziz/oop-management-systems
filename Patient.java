/**
 * Patient class extending Person
 * Demonstrates inheritance and method overriding
 */
public class Patient extends Person {
    private String medicalHistory;
    private String assignedDoctor;
    private String assignedRoom;
    private String admissionDate;
    private String dischargeDate;
    private double medicalFees;
    
    // Default constructor
    public Patient() {
        super();
        this.medicalHistory = "No records";
        this.assignedDoctor = "None";
        this.assignedRoom = "";
        this.admissionDate = "";
        this.dischargeDate = "";
        this.medicalFees = 0.0;
    }
    
    // Parameterized constructor - method overloading
    public Patient(String name, String id, String contact, String medicalHistory) {
        super(name, id, contact);
        this.medicalHistory = medicalHistory;
        this.assignedDoctor = "None";
        this.assignedRoom = "";
        this.admissionDate = "";
        this.dischargeDate = "";
        this.medicalFees = 0.0;
    }
    
    // Getters and setters
    public String getMedicalHistory() {
        return medicalHistory;
    }
    
    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
    
    public String getAssignedDoctor() {
        return assignedDoctor;
    }
    
    public void setAssignedDoctor(String assignedDoctor) {
        this.assignedDoctor = assignedDoctor;
    }
    
    public String getAssignedRoom() {
        return assignedRoom;
    }
    
    public void setAssignedRoom(String assignedRoom) {
        this.assignedRoom = assignedRoom;
    }
    
    public String getAdmissionDate() {
        return admissionDate;
    }
    
    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }
    
    public String getDischargeDate() {
        return dischargeDate;
    }
    
    public void setDischargeDate(String dischargeDate) {
        this.dischargeDate = dischargeDate;
    }
    
    public double getMedicalFees() {
        return medicalFees;
    }
    
    public void setMedicalFees(double medicalFees) {
        this.medicalFees = medicalFees;
    }
    
    // Override displayInfo method - implements abstract method from Person
    @Override
    public void displayInfo() {
        System.out.println("=== Patient Information ===");
        System.out.println("Name: " + name);
        System.out.println("Patient ID: " + id);
        System.out.println("Contact: " + contact);
        System.out.println("Medical History: " + medicalHistory);
        System.out.println("Assigned Doctor: " + assignedDoctor);
        System.out.println("Assigned Room: " + (assignedRoom.isEmpty() ? "None" : assignedRoom));
        System.out.println("Admission Date: " + (admissionDate.isEmpty() ? "Not Admitted" : admissionDate));
        System.out.println("Discharge Date: " + (dischargeDate.isEmpty() ? "Not Discharged" : dischargeDate));
        System.out.println("Medical Fees: $" + medicalFees);
    }
    
    // Overloaded method for patient status
    public void displayPatientStatus() {
        System.out.println("Patient: " + name + " - Status: " + 
            (assignedRoom.isEmpty() ? "Outpatient" : "Admitted in " + assignedRoom));
    }
    
    // Admit patient to hospital
    public void admitPatient(String roomNumber, String doctorName, String admissionDate) {
        this.assignedRoom = roomNumber;
        this.assignedDoctor = doctorName;
        this.admissionDate = admissionDate;
    }
    
    // Discharge patient
    public void dischargePatient(String dischargeDate) {
        this.dischargeDate = dischargeDate;
        this.assignedRoom = "";
        this.assignedDoctor = "None";
    }
    
    // Add medical fees
    public void addMedicalFees(double amount) {
        this.medicalFees += amount;
    }
    
    // Check if patient is currently admitted
    public boolean isAdmitted() {
        return !assignedRoom.isEmpty();
    }
}
