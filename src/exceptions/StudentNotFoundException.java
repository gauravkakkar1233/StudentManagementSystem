package exceptions;

/**
 * Exception thrown when a student is not found
 */
public class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}