package models;

/**
 * Admin class representing an administrative user
 */
public class Admin extends User {
    private static final long serialVersionUID = 1L;
    
    private String department;
    
    public Admin(String userId, String name, String email, String password, String department) {
        super(userId, name, email, password, UserRole.ADMIN);
        this.department = department;
    }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    @Override
    public String toString() {
        return "Admin{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}