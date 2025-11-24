# Student Management System

A comprehensive Java-based Student Management System with console interface supporting admin and student roles.

## Features

### Authentication
- Role-based login (Admin/Student)
- Secure password validation
- Session management

### Student Management (Admin)
- Add new students
- Update student information
- Delete students
- Search students by ID, name, or major
- View all students

### Course Management (Admin)
- Create new courses
- View course details and enrollment
- Enroll students in courses
- Drop students from courses
- Check course capacity

### Grade Management (Admin)
- Assign grades to students
- View grades by student or course
- Calculate GPA
- Generate transcripts

### Student Portal
- View personal profile
- View enrolled courses
- Browse available courses
- View grades and GPA
- Generate transcript

### Data Persistence
- File-based storage using Java serialization
- Automatic save/load functionality
- Data stored in `data/` directory

## Project Structure

StudentManagementSystem/
├── src/\
│   ├── models/\
│   │   ├── User.java (Abstract base class)\
│   │   ├── Student.java\
│   │   ├── Admin.java\
│   │   ├── Course.java\
│   │   └── Grade.java\
│   ├── services/\
│   │   ├── AuthenticationService.java\
│   │   ├── StudentService.java\
│   │   ├── CourseService.java\
│   │   └── GradeService.java\
│   ├── database/\
│   │   └── FileHandler.java\
│   ├── utils/\
│   │   ├── Constants.java\
│   │   ├── ValidationUtils.java\
│   │   └── ConsoleUtils.java\
│   ├── exceptions/\
│   │   ├── StudentNotFoundException.java\
│   │   ├── InvalidGradeException.java\
│   │   ├── CourseFullException.java\
│   │   └── InvalidCredentialsException.java\
│   └── main/\
│       └── MainApplication.java\
├── data/ (created automatically)\
│   ├── students.dat\
│   ├── courses.dat\
│   ├── grades.dat\
│   └── admins.dat\
└── README.md\

## How to Run

1. Compile all Java files:
   ```bash
   javac -d bin src/**/*.java
