package services;

import models.Grade;
import models.Course;
import database.FileHandler;
import exceptions.InvalidGradeException;
import utils.Constants;
import utils.ValidationUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Singleton service for grade management
 */
public class GradeService {
    private static GradeService instance;
    private List<Grade> grades;
    
    private GradeService() {
        grades = new ArrayList<>();
        loadGrades();
    }
    
    public static GradeService getInstance() {
        if (instance == null) {
            instance = new GradeService();
        }
        return instance;
    }
    
    private void loadGrades() {
        try {
            grades = FileHandler.loadFromFile(Constants.GRADES_FILE);
        } catch (IOException | ClassNotFoundException e) {
            grades = new ArrayList<>();
        }
    }
    
    private void saveGrades() throws IOException {
        FileHandler.saveToFile(grades, Constants.GRADES_FILE);
    }
    
    public void assignGrade(Grade grade) throws InvalidGradeException, IOException {
        if (!ValidationUtils.isValidGrade(grade.getNumericGrade())) {
            throw new InvalidGradeException("Grade must be between 0 and 100");
        }
        
        // Remove existing grade if present
        grades.removeIf(g -> g.getStudentId().equals(grade.getStudentId()) 
                && g.getCourseId().equals(grade.getCourseId()));
        
        grades.add(grade);
        saveGrades();
    }
    
    public List<Grade> getGradesByStudent(String studentId) {
        return grades.stream()
                .filter(g -> g.getStudentId().equals(studentId))
                .collect(Collectors.toList());
    }
    
    public List<Grade> getGradesByCourse(String courseId) {
        return grades.stream()
                .filter(g -> g.getCourseId().equals(courseId))
                .collect(Collectors.toList());
    }
    
    public Grade getGrade(String studentId, String courseId) {
        return grades.stream()
                .filter(g -> g.getStudentId().equals(studentId) && g.getCourseId().equals(courseId))
                .findFirst()
                .orElse(null);
    }
    
    public double calculateGPA(String studentId) {
        List<Grade> studentGrades = getGradesByStudent(studentId);
        if (studentGrades.isEmpty()) {
            return 0.0;
        }
        
        CourseService courseService = CourseService.getInstance();
        double totalPoints = 0.0;
        int totalCredits = 0;
        
        for (Grade grade : studentGrades) {
            Course course = courseService.getCourseById(grade.getCourseId());
            if (course != null) {
                totalPoints += grade.getGradePoint() * course.getCredits();
                totalCredits += course.getCredits();
            }
        }
        
        return totalCredits > 0 ? totalPoints / totalCredits : 0.0;
    }
    
    public String generateTranscript(String studentId) {
        List<Grade> studentGrades = getGradesByStudent(studentId);
        CourseService courseService = CourseService.getInstance();
        StringBuilder transcript = new StringBuilder();
        
        transcript.append("\n╔════════════════════════════════════════════════╗\n");
        transcript.append("║              ACADEMIC TRANSCRIPT               ║\n");
        transcript.append("╚════════════════════════════════════════════════╝\n\n");
        
        transcript.append(String.format("%-15s %-25s %-8s %-6s %-8s\n", 
                "Course ID", "Course Name", "Credits", "Grade", "Points"));
        transcript.append("-".repeat(70)).append("\n");
        
        for (Grade grade : studentGrades) {
            Course course = courseService.getCourseById(grade.getCourseId());
            if (course != null) {
                transcript.append(String.format("%-15s %-25s %-8d %-6s %-8.1f\n",
                        course.getCourseId(),
                        course.getCourseName(),
                        course.getCredits(),
                        grade.getLetterGrade(),
                        grade.getGradePoint()));
            }
        }
        
        transcript.append("-".repeat(70)).append("\n");
        transcript.append(String.format("\nCumulative GPA: %.2f\n", calculateGPA(studentId)));
        
        return transcript.toString();
    }
}