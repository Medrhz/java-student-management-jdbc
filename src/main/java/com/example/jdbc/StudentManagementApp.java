package com.example.jdbc;

import com.example.jdbc.dao.StudentDAO;
import com.example.jdbc.dao.AddressDAO;
import com.example.jdbc.dao.CourseDAO;
import com.example.jdbc.model.Student;
import com.example.jdbc.model.Address;
import com.example.jdbc.model.Course;
import com.example.jdbc.util.DatabaseConnection;

import java.util.List;
import java.util.Scanner;

/**
 * Main application class for Student Management System using JDBC
 * Provides a console-based interface for managing students, addresses, and courses
 */
public class StudentManagementApp {
    
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final AddressDAO addressDAO = new AddressDAO();
    private static final CourseDAO courseDAO = new CourseDAO();
    
    public static void main(String[] args) {
        System.out.println("=== Student Management System (JDBC Version) ===");
        System.out.println("Welcome to the Student Management System!");
        
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            System.err.println("Failed to connect to database. Please check your configuration.");
            return;
        }
        
        // Initialize database tables
        initializeTables();
        
        // Main application loop
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    studentManagementMenu();
                    break;
                case 2:
                    courseManagementMenu();
                    break;
                case 3:
                    enrollmentManagementMenu();
                    break;
                case 4:
                    displayAllData();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Initialize database tables
     */
    private static void initializeTables() {
        System.out.println("Initializing database tables...");
        studentDAO.createStudentTable();
        addressDAO.createAddressTable();
        courseDAO.createCourseTable();
        courseDAO.createStudentCoursesTable();
        System.out.println("Database initialization completed.\n");
    }
    
    /**
     * Display main menu
     */
    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Display All Data");
        System.out.println("0. Exit");
        System.out.println("==================");
    }
    
    /**
     * Student management submenu
     */
    private static void studentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Add Address to Student");
            System.out.println("0. Back to Main Menu");
            System.out.println("==========================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    addAddressToStudent();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Course management submenu
     */
    private static void courseManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== COURSE MANAGEMENT ===");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. View Course by ID");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("0. Back to Main Menu");
            System.out.println("=========================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    viewCourseById();
                    break;
                case 4:
                    updateCourse();
                    break;
                case 5:
                    deleteCourse();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    /**
     * Enrollment management submenu
     */
    private static void enrollmentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== ENROLLMENT MANAGEMENT ===");
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. Remove Student from Course");
            System.out.println("3. View Student's Courses");
            System.out.println("4. View Course's Students");
            System.out.println("0. Back to Main Menu");
            System.out.println("=============================");
            
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    enrollStudentInCourse();
                    break;
                case 2:
                    removeStudentFromCourse();
                    break;
                case 3:
                    viewStudentCourses();
                    break;
                case 4:
                    viewCourseStudents();
                    break;
                case 0:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    // Student Management Methods
    
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String name = getStringInput("Enter student name: ");
        String email = getStringInput("Enter student email: ");
        
        Student student = new Student(name, email);
        int studentId = studentDAO.addStudent(student);
        
        if (studentId > 0) {
            System.out.println("Student added successfully with ID: " + studentId);
            
            String addAddress = getStringInput("Do you want to add an address for this student? (y/n): ");
            if (addAddress.toLowerCase().startsWith("y")) {
                addAddressToStudentById(studentId);
            }
        } else {
            System.out.println("Failed to add student.");
        }
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentDAO.getAllStudents();
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
    
    private static void viewStudentById() {
        System.out.println("\n--- View Student by ID ---");
        int id = getIntInput("Enter student ID: ");
        
        Student student = studentDAO.getStudentById(id);
        if (student != null) {
            System.out.println("Student found: " + student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }
    
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = getIntInput("Enter student ID to update: ");
        
        Student existingStudent = studentDAO.getStudentById(id);
        if (existingStudent == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current student: " + existingStudent);
        String name = getStringInput("Enter new name (or press Enter to keep current): ");
        String email = getStringInput("Enter new email (or press Enter to keep current): ");
        
        if (!name.trim().isEmpty()) {
            existingStudent.setName(name);
        }
        if (!email.trim().isEmpty()) {
            existingStudent.setEmail(email);
        }
        
        if (studentDAO.updateStudent(existingStudent)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Failed to update student.");
        }
    }
    
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = getIntInput("Enter student ID to delete: ");
        
        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Student to delete: " + student);
        String confirm = getStringInput("Are you sure you want to delete this student? (y/n): ");
        
        if (confirm.toLowerCase().startsWith("y")) {
            if (studentDAO.deleteStudent(id)) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Failed to delete student.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void addAddressToStudent() {
        System.out.println("\n--- Add Address to Student ---");
        int studentId = getIntInput("Enter student ID: ");
        
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        if (student.getAddress() != null) {
            System.out.println("Student already has an address: " + student.getAddress());
            return;
        }
        
        addAddressToStudentById(studentId);
    }
    
    private static void addAddressToStudentById(int studentId) {
        String street = getStringInput("Enter street: ");
        String city = getStringInput("Enter city: ");
        String zipCode = getStringInput("Enter zip code: ");
        
        Address address = new Address(street, city, zipCode, studentId);
        int addressId = addressDAO.addAddress(address);
        
        if (addressId > 0) {
            System.out.println("Address added successfully with ID: " + addressId);
        } else {
            System.out.println("Failed to add address.");
        }
    }
    
    // Course Management Methods
    
    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");
        String title = getStringInput("Enter course title: ");
        String code = getStringInput("Enter course code: ");
        
        Course course = new Course(title, code);
        int courseId = courseDAO.addCourse(course);
        
        if (courseId > 0) {
            System.out.println("Course added successfully with ID: " + courseId);
        } else {
            System.out.println("Failed to add course.");
        }
    }
    
    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseDAO.getAllCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }
    
    private static void viewCourseById() {
        System.out.println("\n--- View Course by ID ---");
        int id = getIntInput("Enter course ID: ");
        
        Course course = courseDAO.getCourseById(id);
        if (course != null) {
            System.out.println("Course found: " + course);
        } else {
            System.out.println("Course with ID " + id + " not found.");
        }
    }
    
    private static void updateCourse() {
        System.out.println("\n--- Update Course ---");
        int id = getIntInput("Enter course ID to update: ");
        
        Course existingCourse = courseDAO.getCourseById(id);
        if (existingCourse == null) {
            System.out.println("Course with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current course: " + existingCourse);
        String title = getStringInput("Enter new title (or press Enter to keep current): ");
        String code = getStringInput("Enter new code (or press Enter to keep current): ");
        
        if (!title.trim().isEmpty()) {
            existingCourse.setTitle(title);
        }
        if (!code.trim().isEmpty()) {
            existingCourse.setCode(code);
        }
        
        if (courseDAO.updateCourse(existingCourse)) {
            System.out.println("Course updated successfully.");
        } else {
            System.out.println("Failed to update course.");
        }
    }
    
    private static void deleteCourse() {
        System.out.println("\n--- Delete Course ---");
        int id = getIntInput("Enter course ID to delete: ");
        
        Course course = courseDAO.getCourseById(id);
        if (course == null) {
            System.out.println("Course with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Course to delete: " + course);
        String confirm = getStringInput("Are you sure you want to delete this course? (y/n): ");
        
        if (confirm.toLowerCase().startsWith("y")) {
            if (courseDAO.deleteCourse(id)) {
                System.out.println("Course deleted successfully.");
            } else {
                System.out.println("Failed to delete course.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    // Enrollment Management Methods
    
    private static void enrollStudentInCourse() {
        System.out.println("\n--- Enroll Student in Course ---");
        int studentId = getIntInput("Enter student ID: ");
        int courseId = getIntInput("Enter course ID: ");
        
        // Verify student and course exist
        Student student = studentDAO.getStudentById(studentId);
        Course course = courseDAO.getCourseById(courseId);
        
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        if (course == null) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }
        
        if (studentDAO.enrollStudentInCourse(studentId, courseId)) {
            System.out.println("Student " + student.getName() + " enrolled in course " + course.getTitle() + " successfully.");
        } else {
            System.out.println("Failed to enroll student in course. Student may already be enrolled.");
        }
    }
    
    private static void removeStudentFromCourse() {
        System.out.println("\n--- Remove Student from Course ---");
        int studentId = getIntInput("Enter student ID: ");
        int courseId = getIntInput("Enter course ID: ");
        
        if (studentDAO.removeStudentFromCourse(studentId, courseId)) {
            System.out.println("Student removed from course successfully.");
        } else {
            System.out.println("Failed to remove student from course.");
        }
    }
    
    private static void viewStudentCourses() {
        System.out.println("\n--- View Student's Courses ---");
        int studentId = getIntInput("Enter student ID: ");
        
        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student with ID " + studentId + " not found.");
            return;
        }
        
        List<Course> courses = studentDAO.getStudentCourses(studentId);
        System.out.println("Courses for student " + student.getName() + ":");
        
        if (courses.isEmpty()) {
            System.out.println("No courses found for this student.");
        } else {
            for (Course course : courses) {
                System.out.println("  " + course);
            }
        }
    }
    
    private static void viewCourseStudents() {
        System.out.println("\n--- View Course's Students ---");
        int courseId = getIntInput("Enter course ID: ");
        
        Course course = courseDAO.getCourseById(courseId);
        if (course == null) {
            System.out.println("Course with ID " + courseId + " not found.");
            return;
        }
        
        List<Student> students = courseDAO.getCourseStudents(courseId);
        System.out.println("Students enrolled in course " + course.getTitle() + ":");
        
        if (students.isEmpty()) {
            System.out.println("No students found for this course.");
        } else {
            for (Student student : students) {
                System.out.println("  " + student);
            }
        }
    }
    
    private static void displayAllData() {
        System.out.println("\n=== ALL SYSTEM DATA ===");
        
        System.out.println("\n--- Students ---");
        viewAllStudents();
        
        System.out.println("\n--- Courses ---");
        viewAllCourses();
        
        System.out.println("\n======================");
    }
    
    // Utility Methods
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}

