/**
 * Interface for bookable entities
 * Demonstrates interface implementation in OOP
 */
public interface Bookable {
    /**
     * Books the entity
     * @return true if booking successful, false otherwise
     */
    boolean book();
    
    /**
     * Releases/cancels the booking
     * @return true if release successful, false otherwise
     */
    boolean release();
    
    /**
     * Checks if the entity is available
     * @return true if available, false otherwise
     */
    boolean isAvailable();
}
