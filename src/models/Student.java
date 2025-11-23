package models;

import java.util.ArrayList;
import java.util.List;

/**
 * Student class representing a student user
 */
public class Student extends User {
    private static final long serialVersionUID = 1L;
    
    private String major;
    private int enrollmentYear;
    private List<String> enrolledCourses;
    
    public Student(String userId, String name, String email, String password, 
                   String major, int enrollmentYear) {
        super(userId, name, email, password, UserRole.STUDENT);
        this.major = major;
        this.enrollmentYear = enrollmentYear;
        this.enrolledCourses = new ArrayList<>();
    }
    
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    
    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) { this.enrollmentYear = enrollmentYear; }
    
    public List<String> getEnrolledCourses() { return enrolledCourses; }
    
    public void enrollInCourse(String courseId) {
        if (!enrolledCourses.contains(courseId)) {
            enrolledCourses.add(courseId);
        }
    }
    
    public void dropCourse(String courseId) {
        enrolledCourses.remove(courseId);
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", major='" + major + '\'' +
                ", enrollmentYear=" + enrollmentYear +
                ", enrolledCourses=" + enrolledCourses.size() +
                '}';
    }
}