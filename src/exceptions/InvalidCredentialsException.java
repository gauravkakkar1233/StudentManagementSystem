package exceptions;

/**
 * Exception thrown when login credentials are invalid
 */
public class InvalidCredentialsException extends Exception {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}