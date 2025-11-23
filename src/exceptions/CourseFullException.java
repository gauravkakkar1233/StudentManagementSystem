package exceptions;

/**
 * Exception thrown when trying to enroll in a full course
 */
public class CourseFullException extends Exception {
    public CourseFullException(String message) {
        super(message);
    }
}