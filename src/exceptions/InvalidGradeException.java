package exceptions;

/**
 * Exception thrown when an invalid grade is provided
 */
public class InvalidGradeException extends Exception {
    public InvalidGradeException(String message) {
        super(message);
    }
}