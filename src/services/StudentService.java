package services;

import models.Student;
import database.FileHandler;
import exceptions.StudentNotFoundException;
import utils.Constants;
import utils.ValidationUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Singleton service for student management
 */
public class StudentService {
    private static StudentService instance;
    private List<Student> students;
    
    private StudentService() {
        students = new ArrayList<>();
        loadStudents();
    }
    
    public static StudentService getInstance() {
        if (instance == null) {
            instance = new StudentService();
        }
        return instance;
    }
    
    private void loadStudents() {
        try {
            students = FileHandler.loadFromFile(Constants.STUDENTS_FILE);
        } catch (IOException | ClassNotFoundException e) {
            students = new ArrayList<>();
        }
    }
    
    private void saveStudents() throws IOException {
        FileHandler.saveToFile(students, Constants.STUDENTS_FILE);
    }
    
    public void addStudent(Student student) throws IOException {
        if (!ValidationUtils.isValidEmail(student.getEmail())) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        saveStudents();
    }
    
    public Student getStudentById(String studentId) throws StudentNotFoundException {
        return students.stream()
                .filter(s -> s.getUserId().equals(studentId))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException("Student not found: " + studentId));
    }
    
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    public void updateStudent(Student student) throws StudentNotFoundException, IOException {
        Student existing = getStudentById(student.getUserId());
        students.remove(existing);
        students.add(student);
        saveStudents();
    }
    
    public void deleteStudent(String studentId) throws StudentNotFoundException, IOException {
        Student student = getStudentById(studentId);
        students.remove(student);
        saveStudents();
    }
    
    public List<Student> searchStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<Student> getStudentsByMajor(String major) {
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }
    
    public void initializeSampleData() {
        if (students.isEmpty()) {
            students.add(new Student("S001", "Alice Johnson", "alice@university.edu", "pass123", "Computer Science", 2023));
            students.add(new Student("S002", "Bob Smith", "bob@university.edu", "pass123", "Engineering", 2022));
            students.add(new Student("S003", "Carol Davis", "carol@university.edu", "pass123", "Mathematics", 2023));
            try {
                saveStudents();
            } catch (IOException e) {
                System.err.println("Error saving sample students: " + e.getMessage());
            }
        }
    }
}