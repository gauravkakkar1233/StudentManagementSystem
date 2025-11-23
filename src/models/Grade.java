package models;

import java.io.Serializable;

/**
 * Grade class representing a student's grade in a course
 */
public class Grade implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String studentId;
    private String courseId;
    private double numericGrade;
    private String letterGrade;
    private String semester;
    
    public Grade(String studentId, String courseId, double numericGrade, String semester) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.numericGrade = numericGrade;
        this.letterGrade = calculateLetterGrade(numericGrade);
        this.semester = semester;
    }
    
    private String calculateLetterGrade(double grade) {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }
    
    public double getGradePoint() {
        switch (letterGrade) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default: return 0.0;
        }
    }
    
    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }
    public double getNumericGrade() { return numericGrade; }
    public void setNumericGrade(double numericGrade) {
        this.numericGrade = numericGrade;
        this.letterGrade = calculateLetterGrade(numericGrade);
    }
    public String getLetterGrade() { return letterGrade; }
    public String getSemester() { return semester; }
    public void setSemester(String semester) { this.semester = semester; }
    
    @Override
    public String toString() {
        return "Grade{" +
                "studentId='" + studentId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", numericGrade=" + numericGrade +
                ", letterGrade='" + letterGrade + '\'' +
                ", semester='" + semester + '\'' +
                '}';
    }
}