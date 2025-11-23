package models;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Course class representing a course in the system
 */
public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String courseId;
    private String courseName;
    private String instructor;
    private int credits;
    private int capacity;
    private List<String> enrolledStudents;
    
    public Course(String courseId, String courseName, String instructor, int credits, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.credits = credits;
        this.capacity = capacity;
        this.enrolledStudents = new ArrayList<>();
    }
    
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    
    public List<String> getEnrolledStudents() { return enrolledStudents; }
    
    public boolean isFull() {
        return enrolledStudents.size() >= capacity;
    }
    
    public boolean addStudent(String studentId) {
        if (!isFull() && !enrolledStudents.contains(studentId)) {
            enrolledStudents.add(studentId);
            return true;
        }
        return false;
    }
    
    public void removeStudent(String studentId) {
        enrolledStudents.remove(studentId);
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", instructor='" + instructor + '\'' +
                ", credits=" + credits +
                ", enrolled=" + enrolledStudents.size() + "/" + capacity +
                '}';
    }
}