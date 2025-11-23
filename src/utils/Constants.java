package utils;

/**
 * Application constants
 */
public class Constants {
    public static final String DATA_DIRECTORY = "data/";
    public static final String STUDENTS_FILE = DATA_DIRECTORY + "students.dat";
    public static final String COURSES_FILE = DATA_DIRECTORY + "courses.dat";
    public static final String GRADES_FILE = DATA_DIRECTORY + "grades.dat";
    public static final String ADMINS_FILE = DATA_DIRECTORY + "admins.dat";
    
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    public static final int MIN_PASSWORD_LENGTH = 6;
}