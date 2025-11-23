package main;

import models.*;
import services.*;
import exceptions.*;
import utils.ConsoleUtils;
import utils.ValidationUtils;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class with console menu system
 */
public class MainApplication {
    private static Scanner scanner = new Scanner(System.in);
    private static AuthenticationService authService = AuthenticationService.getInstance();
    private static StudentService studentService = StudentService.getInstance();
    private static CourseService courseService = CourseService.getInstance();
    private static GradeService gradeService = GradeService.getInstance();
    
    public static void main(String[] args) {
        initializeSystem();
        
        while (true) {
            if (!authService.isLoggedIn()) {
                showLoginMenu();
            } else {
                User currentUser = authService.getCurrentUser();
                if (currentUser.getRole() == User.UserRole.ADMIN) {
                    showAdminMenu();
                } else {
                    showStudentMenu();
                }
            }
        }
    }
    
    private static void initializeSystem() {
        System.out.println("Initializing Student Management System...");
        authService.initializeData();
        studentService.initializeSampleData();
        courseService.initializeSampleData();
        System.out.println("System initialized successfully!\n");
    }
    
    private static void showLoginMenu() {
        ConsoleUtils.printHeader("STUDENT MANAGEMENT SYSTEM");
        System.out.println("1. Login as Admin");
        System.out.println("2. Login as Student");
        System.out.println("3. Exit");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                login(User.UserRole.ADMIN);
                break;
            case 2:
                login(User.UserRole.STUDENT);
                break;
            case 3:
                System.out.println("\nThank you for using Student Management System!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }
    
    private static void login(User.UserRole role) {
        System.out.print("\nUser ID: ");
        String userId = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        
        try {
            User user = authService.login(userId, password, role);
            System.out.println("\n✓ Login successful! Welcome, " + user.getName());
            Thread.sleep(1000);
        } catch (InvalidCredentialsException e) {
            System.out.println("\n✗ Login failed: " + e.getMessage());
            pauseAndContinue();
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
            pauseAndContinue();
        }
    }
    
    private static void showAdminMenu() {
        ConsoleUtils.printHeader("ADMIN DASHBOARD");
        Admin admin = (Admin) authService.getCurrentUser();
        System.out.println("Logged in as: " + admin.getName() + " (" + admin.getDepartment() + ")");
        ConsoleUtils.printSeparator();
        
        System.out.println("\n1.  Student Management");
        System.out.println("2.  Course Management");
        System.out.println("3.  Grade Management");
        System.out.println("4.  View All Students");
        System.out.println("5.  View All Courses");
        System.out.println("6.  View Student Transcript");
        System.out.println("7.  Enrollment Reports");
        System.out.println("8.  Logout");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1: studentManagementMenu(); break;
            case 2: courseManagementMenu(); break;
            case 3: gradeManagementMenu(); break;
            case 4: viewAllStudents(); break;
            case 5: viewAllCourses(); break;
            case 6: viewStudentTranscript(); break;
            case 7: viewEnrollmentReports(); break;
            case 8: 
                authService.logout();
                System.out.println("\n✓ Logged out successfully!");
                pauseAndContinue();
                break;
            default: 
                System.out.println("Invalid choice!");
                pauseAndContinue();
        }
    }
    
    private static void studentManagementMenu() {
        ConsoleUtils.printHeader("STUDENT MANAGEMENT");
        System.out.println("1. Add New Student");
        System.out.println("2. Update Student");
        System.out.println("3. Delete Student");
        System.out.println("4. Search Student");
        System.out.println("5. Back to Main Menu");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1: addStudent(); break;
            case 2: updateStudent(); break;
            case 3: deleteStudent(); break;
            case 4: searchStudent(); break;
            case 5: return;
            default: 
                System.out.println("Invalid choice!");
                pauseAndContinue();
        }
    }
    
    private static void addStudent() {
        ConsoleUtils.printHeader("ADD NEW STUDENT");
        
        try {
            System.out.print("Student ID: ");
            String id = scanner.nextLine().trim();
            
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Email: ");
            String email = scanner.nextLine().trim();
            
            if (!ValidationUtils.isValidEmail(email)) {
                System.out.println("\n✗ Invalid email format!");
                pauseAndContinue();
                return;
            }
            
            System.out.print("Password: ");
            String password = scanner.nextLine().trim();
            
            if (!ValidationUtils.isValidPassword(password)) {
                System.out.println("\n✗ Password must be at least 6 characters!");
                pauseAndContinue();
                return;
            }
            
            System.out.print("Major: ");
            String major = scanner.nextLine().trim();
            
            System.out.print("Enrollment Year: ");
            int year = getIntInput();
            
            Student student = new Student(id, name, email, password, major, year);
            studentService.addStudent(student);
            
            System.out.println("\n✓ Student added successfully!");
        } catch (Exception e) {
            System.out.println("\n✗ Error adding student: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void showStudentMenu() {
        ConsoleUtils.printHeader("STUDENT PORTAL");
        Student student = (Student) authService.getCurrentUser();
        System.out.println("Logged in as: " + student.getName() + " (" + student.getMajor() + ")");
        ConsoleUtils.printSeparator();
        
        System.out.println("\n1. View My Profile");
        System.out.println("2. View My Courses");
        System.out.println("3. View Available Courses");
        System.out.println("4. View My Grades");
        System.out.println("5. View My Transcript");
        System.out.println("6. Calculate My GPA");
        System.out.println("7. Logout");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1: viewStudentProfile(); break;
            case 2: viewMyCourses(); break;
            case 3: viewAvailableCourses(); break;
            case 4: viewMyGrades(); break;
            case 5: viewMyTranscript(); break;
            case 6: viewMyGPA(); break;
            case 7: 
                authService.logout();
                System.out.println("\n✓ Logged out successfully!");
                pauseAndContinue();
                break;
            default: 
                System.out.println("Invalid choice!");
                pauseAndContinue();
        }
    }
    
    private static void viewStudentProfile() {
        ConsoleUtils.printHeader("MY PROFILE");
        
        Student student = (Student) authService.getCurrentUser();
        displayStudentDetails(student);
        pauseAndContinue();
    }
    
    private static void viewMyCourses() {
        ConsoleUtils.printHeader("MY COURSES");
        
        Student student = (Student) authService.getCurrentUser();
        List<String> enrolledCourses = student.getEnrolledCourses();
        
        if (enrolledCourses.isEmpty()) {
            System.out.println("\nYou are not enrolled in any courses.");
        } else {
            System.out.println("\n" + String.format("%-12s %-30s %-20s %-8s", 
                    "Course ID", "Course Name", "Instructor", "Credits"));
            ConsoleUtils.printSeparator();
            
            for (String courseId : enrolledCourses) {
                Course course = courseService.getCourseById(courseId);
                if (course != null) {
                    System.out.println(String.format("%-12s %-30s %-20s %-8d",
                            course.getCourseId(),
                            course.getCourseName(),
                            course.getInstructor(),
                            course.getCredits()));
                }
            }
        }
        pauseAndContinue();
    }
    
    private static void viewAvailableCourses() {
        ConsoleUtils.printHeader("AVAILABLE COURSES");
        
        List<Course> courses = courseService.getAvailableCourses();
        
        if (courses.isEmpty()) {
            System.out.println("\nNo available courses at this time.");
        } else {
            System.out.println("\n" + String.format("%-12s %-30s %-20s %-8s %-12s", 
                    "Course ID", "Course Name", "Instructor", "Credits", "Availability"));
            ConsoleUtils.printSeparator();
            
            for (Course course : courses) {
                int available = course.getCapacity() - course.getEnrolledStudents().size();
                System.out.println(String.format("%-12s %-30s %-20s %-8d %-12s",
                        course.getCourseId(),
                        course.getCourseName(),
                        course.getInstructor(),
                        course.getCredits(),
                        available + " seats"));
            }
        }
        pauseAndContinue();
    }
    
    private static void viewMyGrades() {
        ConsoleUtils.printHeader("MY GRADES");
        
        Student student = (Student) authService.getCurrentUser();
        List<Grade> grades = gradeService.getGradesByStudent(student.getUserId());
        
        if (grades.isEmpty()) {
            System.out.println("\nNo grades available yet.");
        } else {
            System.out.println("\n" + String.format("%-15s %-30s %-10s %-10s %-10s", 
                    "Course ID", "Course Name", "Grade", "Points", "Semester"));
            ConsoleUtils.printSeparator();
            
            for (Grade grade : grades) {
                Course course = courseService.getCourseById(grade.getCourseId());
                String courseName = course != null ? course.getCourseName() : "Unknown";
                System.out.println(String.format("%-15s %-30s %-10s %-10.1f %-10s",
                        grade.getCourseId(),
                        courseName,
                        grade.getLetterGrade() + " (" + grade.getNumericGrade() + ")",
                        grade.getGradePoint(),
                        grade.getSemester()));
            }
        }
        pauseAndContinue();
    }
    
    private static void viewMyTranscript() {
        Student student = (Student) authService.getCurrentUser();
        String transcript = gradeService.generateTranscript(student.getUserId());
        System.out.println(transcript);
        pauseAndContinue();
    }
    
    private static void viewMyGPA() {
        ConsoleUtils.printHeader("MY GPA");
        
        Student student = (Student) authService.getCurrentUser();
        double gpa = gradeService.calculateGPA(student.getUserId());
        
        System.out.println("\nYour Current GPA: " + String.format("%.2f", gpa));
        
        if (gpa >= 3.5) {
            System.out.println("Status: Dean's List - Excellent!");
        } else if (gpa >= 3.0) {
            System.out.println("Status: Good Standing");
        } else if (gpa >= 2.0) {
            System.out.println("Status: Satisfactory");
        } else {
            System.out.println("Status: Academic Warning");
        }
        
        pauseAndContinue();
    }
    
    // Helper methods
    private static void displayStudentDetails(Student student) {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║              STUDENT INFORMATION               ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("\nStudent ID      : " + student.getUserId());
        System.out.println("Name            : " + student.getName());
        System.out.println("Email           : " + student.getEmail());
        System.out.println("Major           : " + student.getMajor());
        System.out.println("Enrollment Year : " + student.getEnrollmentYear());
        System.out.println("Enrolled Courses: " + student.getEnrolledCourses().size());
        
        double gpa = gradeService.calculateGPA(student.getUserId());
        System.out.println("Current GPA     : " + String.format("%.2f", gpa));
    }
    
    private static void displayStudentList(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
        } else {
            System.out.println("\n" + String.format("%-12s %-25s %-30s %-20s %-6s", 
                    "Student ID", "Name", "Email", "Major", "Year"));
            ConsoleUtils.printSeparator();
            
            for (Student student : students) {
                System.out.println(String.format("%-12s %-25s %-30s %-20s %-6d",
                        student.getUserId(),
                        student.getName(),
                        student.getEmail(),
                        student.getMajor(),
                        student.getEnrollmentYear()));
            }
            System.out.println("\nTotal students: " + students.size());
        }
    }
    
    private static int getIntInput() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void pauseAndContinue() {
        System.out.print("\nPress Enter to continue...");
        try {
            scanner.nextLine();
        } catch (Exception e) {
            // Ignore
        }
    }
    
    // Additional admin methods
    private static void updateStudent() {
        ConsoleUtils.printHeader("UPDATE STUDENT");
        
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        
        try {
            Student student = studentService.getStudentById(id);
            
            System.out.println("\nCurrent Details:");
            System.out.println(student);
            
            System.out.print("\nNew Name (press Enter to keep current): ");
            String name = scanner.nextLine().trim();
            if (!name.isEmpty()) student.setName(name);
            
            System.out.print("New Email (press Enter to keep current): ");
            String email = scanner.nextLine().trim();
            if (!email.isEmpty() && ValidationUtils.isValidEmail(email)) {
                student.setEmail(email);
            }
            
            System.out.print("New Major (press Enter to keep current): ");
            String major = scanner.nextLine().trim();
            if (!major.isEmpty()) student.setMajor(major);
            
            studentService.updateStudent(student);
            System.out.println("\n✓ Student updated successfully!");
        } catch (StudentNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n✗ Error updating student: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void deleteStudent() {
        ConsoleUtils.printHeader("DELETE STUDENT");
        
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();
        
        try {
            Student student = studentService.getStudentById(id);
            System.out.println("\nStudent to delete:");
            System.out.println(student);
            
            System.out.print("\nAre you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim();
            
            if (confirm.equalsIgnoreCase("yes")) {
                studentService.deleteStudent(id);
                System.out.println("\n✓ Student deleted successfully!");
            } else {
                System.out.println("\n✗ Deletion cancelled.");
            }
        } catch (StudentNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n✗ Error deleting student: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void searchStudent() {
        ConsoleUtils.printHeader("SEARCH STUDENT");
        
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. Search by Major");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        try {
            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = scanner.nextLine().trim();
                    Student student = studentService.getStudentById(id);
                    displayStudentDetails(student);
                    break;
                case 2:
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine().trim();
                    List<Student> byName = studentService.searchStudentsByName(name);
                    displayStudentList(byName);
                    break;
                case 3:
                    System.out.print("Enter Major: ");
                    String major = scanner.nextLine().trim();
                    List<Student> byMajor = studentService.getStudentsByMajor(major);
                    displayStudentList(byMajor);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } catch (StudentNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void courseManagementMenu() {
        ConsoleUtils.printHeader("COURSE MANAGEMENT");
        System.out.println("1. Add New Course");
        System.out.println("2. View Course Details");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Drop Student from Course");
        System.out.println("5. Back to Main Menu");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1: addCourse(); break;
            case 2: viewCourseDetails(); break;
            case 3: enrollStudentInCourse(); break;
            case 4: dropStudentFromCourse(); break;
            case 5: return;
            default: 
                System.out.println("Invalid choice!");
                pauseAndContinue();
        }
    }
    
    private static void addCourse() {
        ConsoleUtils.printHeader("ADD NEW COURSE");
        
        try {
            System.out.print("Course ID: ");
            String id = scanner.nextLine().trim();
            
            System.out.print("Course Name: ");
            String name = scanner.nextLine().trim();
            
            System.out.print("Instructor: ");
            String instructor = scanner.nextLine().trim();
            
            System.out.print("Credits: ");
            int credits = getIntInput();
            
            if (!ValidationUtils.isValidCredits(credits)) {
                System.out.println("\n✗ Credits must be between 1 and 6!");
                pauseAndContinue();
                return;
            }
            
            System.out.print("Capacity: ");
            int capacity = getIntInput();
            
            Course course = new Course(id, name, instructor, credits, capacity);
            courseService.addCourse(course);
            
            System.out.println("\n✓ Course added successfully!");
        } catch (Exception e) {
            System.out.println("\n✗ Error adding course: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void viewCourseDetails() {
        ConsoleUtils.printHeader("COURSE DETAILS");
        
        System.out.print("Enter Course ID: ");
        String id = scanner.nextLine().trim();
        
        Course course = courseService.getCourseById(id);
        if (course != null) {
            System.out.println("\n" + course);
            System.out.println("\nEnrolled Students: " + course.getEnrolledStudents().size() + "/" + course.getCapacity());
            System.out.println("\nStudent List:");
            for (String studentId : course.getEnrolledStudents()) {
                try {
                    Student student = studentService.getStudentById(studentId);
                    System.out.println("  - " + studentId + ": " + student.getName());
                } catch (StudentNotFoundException e) {
                    System.out.println("  - " + studentId + ": (Student not found)");
                }
            }
        } else {
            System.out.println("\n✗ Course not found!");
        }
        pauseAndContinue();
    }
    
    private static void enrollStudentInCourse() {
        ConsoleUtils.printHeader("ENROLL STUDENT");
        
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine().trim();
        
        System.out.print("Course ID: ");
        String courseId = scanner.nextLine().trim();
        
        try {
            Student student = studentService.getStudentById(studentId);
            courseService.enrollStudent(courseId, studentId);
            student.enrollInCourse(courseId);
            studentService.updateStudent(student);
            
            System.out.println("\n✓ Student enrolled successfully!");
        } catch (StudentNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (CourseFullException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void dropStudentFromCourse() {
        ConsoleUtils.printHeader("DROP STUDENT FROM COURSE");
        
        System.out.print("Student ID: ");
        String studentId = scanner.nextLine().trim();
        
        System.out.print("Course ID: ");
        String courseId = scanner.nextLine().trim();
        
        try {
            Student student = studentService.getStudentById(studentId);
            courseService.dropStudent(courseId, studentId);
            student.dropCourse(courseId);
            studentService.updateStudent(student);
            
            System.out.println("\n✓ Student dropped from course successfully!");
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void gradeManagementMenu() {
        ConsoleUtils.printHeader("GRADE MANAGEMENT");
        System.out.println("1. Assign Grade");
        System.out.println("2. View Student Grades");
        System.out.println("3. View Course Grades");
        System.out.println("4. Calculate Student GPA");
        System.out.println("5. Back to Main Menu");
        System.out.print("\nEnter choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1: assignGrade(); break;
            case 2: viewStudentGrades(); break;
            case 3: viewCourseGrades(); break;
            case 4: calculateGPA(); break;
            case 5: return;
            default: 
                System.out.println("Invalid choice!");
                pauseAndContinue();
        }
    }
    
    private static void assignGrade() {
        ConsoleUtils.printHeader("ASSIGN GRADE");
        
        try {
            System.out.print("Student ID: ");
            String studentId = scanner.nextLine().trim();
            
            System.out.print("Course ID: ");
            String courseId = scanner.nextLine().trim();
            
            System.out.print("Numeric Grade (0-100): ");
            double numericGrade = Double.parseDouble(scanner.nextLine().trim());
            
            System.out.print("Semester (e.g., Fall 2023): ");
            String semester = scanner.nextLine().trim();
            
            Grade grade = new Grade(studentId, courseId, numericGrade, semester);
            gradeService.assignGrade(grade);
            
            System.out.println("\n✓ Grade assigned successfully!");
            System.out.println("Letter Grade: " + grade.getLetterGrade());
            System.out.println("Grade Points: " + grade.getGradePoint());
        } catch (InvalidGradeException e) {
            System.out.println("\n✗ " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void viewStudentGrades() {
        ConsoleUtils.printHeader("STUDENT GRADES");
        
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();
        
        List<Grade> grades = gradeService.getGradesByStudent(studentId);
        
        if (grades.isEmpty()) {
            System.out.println("\nNo grades found for this student.");
        } else {
            System.out.println("\n" + String.format("%-15s %-25s %-10s %-8s", 
                    "Course ID", "Course Name", "Grade", "Points"));
            ConsoleUtils.printSeparator();
            
            for (Grade grade : grades) {
                Course course = courseService.getCourseById(grade.getCourseId());
                String courseName = course != null ? course.getCourseName() : "Unknown";
                System.out.println(String.format("%-15s %-25s %-10s %-8.1f",
                        grade.getCourseId(),
                        courseName,
                        grade.getLetterGrade() + " (" + grade.getNumericGrade() + ")",
                        grade.getGradePoint()));
            }
            
            double gpa = gradeService.calculateGPA(studentId);
            System.out.println("\nCumulative GPA: " + String.format("%.2f", gpa));
        }
        pauseAndContinue();
    }
    
    private static void viewCourseGrades() {
        ConsoleUtils.printHeader("COURSE GRADES");
        
        System.out.print("Enter Course ID: ");
        String courseId = scanner.nextLine().trim();
        
        List<Grade> grades = gradeService.getGradesByCourse(courseId);
        
        if (grades.isEmpty()) {
            System.out.println("\nNo grades found for this course.");
        } else {
            Course course = courseService.getCourseById(courseId);
            if (course != null) {
                System.out.println("\nCourse: " + course.getCourseName());
            }
            
            System.out.println("\n" + String.format("%-15s %-25s %-10s %-8s", 
                    "Student ID", "Student Name", "Grade", "Points"));
            ConsoleUtils.printSeparator();
            
            for (Grade grade : grades) {
                try {
                    Student student = studentService.getStudentById(grade.getStudentId());
                    System.out.println(String.format("%-15s %-25s %-10s %-8.1f",
                            grade.getStudentId(),
                            student.getName(),
                            grade.getLetterGrade() + " (" + grade.getNumericGrade() + ")",
                            grade.getGradePoint()));
                } catch (StudentNotFoundException e) {
                    System.out.println(String.format("%-15s %-25s %-10s %-8.1f",
                            grade.getStudentId(),
                            "Unknown",
                            grade.getLetterGrade() + " (" + grade.getNumericGrade() + ")",
                            grade.getGradePoint()));
                }
            }
        }
        pauseAndContinue();
    }
    
    private static void calculateGPA() {
        ConsoleUtils.printHeader("CALCULATE GPA");
        
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();
        
        double gpa = gradeService.calculateGPA(studentId);
        System.out.println("\nStudent GPA: " + String.format("%.2f", gpa));
        
        pauseAndContinue();
    }
    
    private static void viewAllStudents() {
        ConsoleUtils.printHeader("ALL STUDENTS");
        
        List<Student> students = studentService.getAllStudents();
        displayStudentList(students);
        pauseAndContinue();
    }
    
    private static void viewAllCourses() {
        ConsoleUtils.printHeader("ALL COURSES");
        
        List<Course> courses = courseService.getAllCourses();
        
        if (courses.isEmpty()) {
            System.out.println("\nNo courses available.");
        } else {
            System.out.println("\n" + String.format("%-12s %-30s %-20s %-8s %-12s", 
                    "Course ID", "Course Name", "Instructor", "Credits", "Enrollment"));
            ConsoleUtils.printSeparator();
            
            for (Course course : courses) {
                System.out.println(String.format("%-12s %-30s %-20s %-8d %-12s",
                        course.getCourseId(),
                        course.getCourseName(),
                        course.getInstructor(),
                        course.getCredits(),
                        course.getEnrolledStudents().size() + "/" + course.getCapacity()));
            }
        }
        pauseAndContinue();
    }
    
    private static void viewStudentTranscript() {
        ConsoleUtils.printHeader("STUDENT TRANSCRIPT");
        
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine().trim();
        
        try {
            Student student = studentService.getStudentById(studentId);
            System.out.println("\nStudent: " + student.getName());
            System.out.println("Major: " + student.getMajor());
            System.out.println("Enrollment Year: " + student.getEnrollmentYear());
            
            String transcript = gradeService.generateTranscript(studentId);
            System.out.println(transcript);
        } catch (StudentNotFoundException e) {
            System.out.println("\n✗ " + e.getMessage());
        }
        pauseAndContinue();
    }
    
    private static void viewEnrollmentReports() {
        ConsoleUtils.printHeader("ENROLLMENT REPORTS");
        
        List<Course> courses = courseService.getAllCourses();
        
        System.out.println("\nCourse Enrollment Summary:");
        ConsoleUtils.printSeparator();
        
        int totalCapacity = 0;
        int totalEnrolled = 0;
        
        for (Course course : courses) {
            int enrolled = course.getEnrolledStudents().size();
            int capacity = course.getCapacity();
            double percentage = capacity > 0 ? (enrolled * 100.0 / capacity) : 0;
            
            System.out.println(String.format("%-12s %-30s: %3d/%3d (%.1f%%)",
                    course.getCourseId(),
                    course.getCourseName(),
                    enrolled,
                    capacity,
                    percentage));
            
            totalCapacity += capacity;
            totalEnrolled += enrolled;
        }
        
        ConsoleUtils.printSeparator();
        double overallPercentage = totalCapacity > 0 ? (totalEnrolled * 100.0 / totalCapacity) : 0;
        System.out.println(String.format("\nOverall Enrollment: %d/%d (%.1f%%)",
                totalEnrolled, totalCapacity, overallPercentage));
        
        pauseAndContinue();
    }
}