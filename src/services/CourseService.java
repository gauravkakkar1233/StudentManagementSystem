package services;

import models.Course;
import database.FileHandler;
import exceptions.CourseFullException;
import utils.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Singleton service for course management
 */
public class CourseService {
    private static CourseService instance;
    private List<Course> courses;
    
    private CourseService() {
        courses = new ArrayList<>();
        loadCourses();
    }
    
    public static CourseService getInstance() {
        if (instance == null) {
            instance = new CourseService();
        }
        return instance;
    }
    
    private void loadCourses() {
        try {
            courses = FileHandler.loadFromFile(Constants.COURSES_FILE);
        } catch (IOException | ClassNotFoundException e) {
            courses = new ArrayList<>();
        }
    }
    
    private void saveCourses() throws IOException {
        FileHandler.saveToFile(courses, Constants.COURSES_FILE);
    }
    
    public void addCourse(Course course) throws IOException {
        courses.add(course);
        saveCourses();
    }
    
    public Course getCourseById(String courseId) {
        return courses.stream()
                .filter(c -> c.getCourseId().equals(courseId))
                .findFirst()
                .orElse(null);
    }
    
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }
    
    public void enrollStudent(String courseId, String studentId) throws CourseFullException, IOException {
        Course course = getCourseById(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found: " + courseId);
        }
        
        if (course.isFull()) {
            throw new CourseFullException("Course is full: " + course.getCourseName());
        }
        
        course.addStudent(studentId);
        saveCourses();
    }
    
    public void dropStudent(String courseId, String studentId) throws IOException {
        Course course = getCourseById(courseId);
        if (course != null) {
            course.removeStudent(studentId);
            saveCourses();
        }
    }
    
    public List<Course> getAvailableCourses() {
        return courses.stream()
                .filter(c -> !c.isFull())
                .collect(Collectors.toList());
    }
    
    public void initializeSampleData() {
        if (courses.isEmpty()) {
            courses.add(new Course("CS101", "Introduction to Programming", "Dr. Smith", 3, 30));
            courses.add(new Course("CS201", "Data Structures", "Dr. Johnson", 4, 25));
            courses.add(new Course("MATH101", "Calculus I", "Dr. Williams", 4, 35));
            courses.add(new Course("ENG101", "English Composition", "Dr. Brown", 3, 30));
            try {
                saveCourses();
            } catch (IOException e) {
                System.err.println("Error saving sample courses: " + e.getMessage());
            }
        }
    }
}