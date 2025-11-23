package services;

import models.*;
import database.FileHandler;
import exceptions.InvalidCredentialsException;
import utils.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Singleton service for user authentication
 */
public class AuthenticationService {
    private static AuthenticationService instance;
    private User currentUser;
    private List<Admin> admins;
    
    private AuthenticationService() {
        admins = new ArrayList<>();
        loadAdmins();
        // Ensure default admin exists
        if (admins.isEmpty()) {
            createDefaultAdmin();
        }
    }
    
    public static AuthenticationService getInstance() {
        if (instance == null) {
            instance = new AuthenticationService();
        }
        return instance;
    }
    
    private void loadAdmins() {
        try {
            admins = FileHandler.loadFromFile(Constants.ADMINS_FILE);
            System.out.println("Loaded " + admins.size() + " admin accounts");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("No existing admin data found, creating default admin...");
            admins = new ArrayList<>();
            createDefaultAdmin();
        }
    }
    
    private void createDefaultAdmin() {
        Admin defaultAdmin = new Admin("admin1", "System Admin", "admin@university.edu", "admin123", "Administration");
        admins.add(defaultAdmin);
        saveAdmins();
        System.out.println("Default admin created: admin1 / admin123");
    }
    
    private void saveAdmins() {
        try {
            FileHandler.saveToFile(admins, Constants.ADMINS_FILE);
        } catch (IOException e) {
            System.err.println("Error saving admins: " + e.getMessage());
        }
    }
    
    public User login(String userId, String password, User.UserRole role) throws InvalidCredentialsException {
        if (role == User.UserRole.ADMIN) {
            for (Admin admin : admins) {
                if (admin.getUserId().equals(userId) && admin.getPassword().equals(password)) {
                    currentUser = admin;
                    return admin;
                }
            }
            throw new InvalidCredentialsException("Invalid admin credentials");
        } else {
            StudentService studentService = StudentService.getInstance();
            try {
                Student student = studentService.getStudentById(userId);
                if (student != null && student.getPassword().equals(password)) {
                    currentUser = student;
                    return student;
                }
            } catch (Exception e) {
                // Student not found
            }
            throw new InvalidCredentialsException("Invalid student credentials");
        }
    }
    
    public void logout() {
        currentUser = null;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public void initializeData() {
        saveAdmins();
    }
}