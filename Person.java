/**
 * Abstract base class for all persons in the system
 * Demonstrates abstraction and inheritance
 */
public abstract class Person {
    protected String name;
    protected String id;
    protected String contact;
    
    // Default constructor
    public Person() {
        this.name = "";
        this.id = "";
        this.contact = "";
    }
    
    // Parameterized constructor - method overloading
    public Person(String name, String id, String contact) {
        this.name = name;
        this.id = id;
        this.contact = contact;
    }
    
    // Getters and setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getContact() {
        return contact;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }
    
    // Abstract method for displaying person information - must be implemented by subclasses
    public abstract void displayInfo();
    
    // Overloaded display method
    public void displayInfo(boolean showDetails) {
        displayInfo();
        if (showDetails) {
            System.out.println("Additional details can be shown here");
        }
    }
}
