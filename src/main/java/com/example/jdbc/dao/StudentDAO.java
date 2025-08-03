package com.example.jdbc.dao;

import com.example.jdbc.model.Student;
import com.example.jdbc.model.Address;
import com.example.jdbc.model.Course;
import com.example.jdbc.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Student entity
 * Handles all database operations related to students
 */
public class StudentDAO {

    /**
     * Create the students table if it doesn't exist
     */
    public void createStudentTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS students (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY," +
                                "name VARCHAR(255) NOT NULL," +
                                "email VARCHAR(255) NOT NULL UNIQUE" +
                                ")";
        
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            
            statement.execute(createTableSQL);
            System.out.println("Students table created or already exists.");
            
        } catch (SQLException e) {
            System.err.println("Error creating students table: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Add a new student to the database
     * @param student Student object to add
     * @return Generated student ID, or -1 if failed
     */
    public int addStudent(Student student) {
        String insertSQL = "INSERT INTO students (name, email) VALUES (?, ?)";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                // Get the generated ID
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        student.setId(generatedId);
                        System.out.println("Student added successfully with ID: " + generatedId);
                        return generatedId;
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding student: " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1;
    }

    /**
     * Get a student by ID
     * @param id Student ID
     * @return Student object or null if not found
     */
    public Student getStudentById(int id) {
        String selectSQL = "SELECT s.id, s.name, s.email, " +
                          "a.id as address_id, a.street, a.city, a.zip_code " +
                          "FROM students s " +
                          "LEFT JOIN addresses a ON s.id = a.student_id " +
                          "WHERE s.id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(selectSQL)) {
            
            preparedStatement.setInt(1, id);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email")
                    );
                    
                    // Check if address exists
                    int addressId = resultSet.getInt("address_id");
                    if (!resultSet.wasNull()) {
                        Address address = new Address(
                            addressId,
                            resultSet.getString("street"),
                            resultSet.getString("city"),
                            resultSet.getString("zip_code"),
                            student.getId()
                        );
                        student.setAddress(address);
                    }
                    
                    return student;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting student by ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    /**
     * Get all students from the database
     * @return List of all students
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String selectSQL = "SELECT s.id, s.name, s.email, " +
                          "a.id as address_id, a.street, a.city, a.zip_code " +
                          "FROM students s " +
                          "LEFT JOIN addresses a ON s.id = a.student_id";
        
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(selectSQL)) {
            
            while (resultSet.next()) {
                Student student = new Student(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("email")
                );
                
                // Check if address exists
                int addressId = resultSet.getInt("address_id");
                if (!resultSet.wasNull()) {
                    Address address = new Address(
                        addressId,
                        resultSet.getString("street"),
                        resultSet.getString("city"),
                        resultSet.getString("zip_code"),
                        student.getId()
                    );
                    student.setAddress(address);
                }
                
                students.add(student);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all students: " + e.getMessage());
            e.printStackTrace();
        }
        
        return students;
    }

    /**
     * Update an existing student
     * @param student Student object with updated information
     * @return true if update was successful, false otherwise
     */
    public boolean updateStudent(Student student) {
        String updateSQL = "UPDATE students SET name = ?, email = ? WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {
            
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getId());
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Student updated successfully: " + student.getName());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating student: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Delete a student by ID
     * @param id Student ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteStudent(int id) {
        String deleteSQL = "DELETE FROM students WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
            
            preparedStatement.setInt(1, id);
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Student with ID " + id + " deleted successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Get courses enrolled by a student
     * @param studentId Student ID
     * @return List of courses
     */
    public List<Course> getStudentCourses(int studentId) {
        List<Course> courses = new ArrayList<>();
        String selectSQL = "SELECT c.id, c.title, c.code " +
                          "FROM courses c " +
                          "INNER JOIN student_courses sc ON c.id = sc.course_id " +
                          "WHERE sc.student_id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(selectSQL)) {
            
            preparedStatement.setInt(1, studentId);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Course course = new Course(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("code")
                    );
                    courses.add(course);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting student courses: " + e.getMessage());
            e.printStackTrace();
        }
        
        return courses;
    }

    /**
     * Enroll a student in a course
     * @param studentId Student ID
     * @param courseId Course ID
     * @return true if enrollment was successful, false otherwise
     */
    public boolean enrollStudentInCourse(int studentId, int courseId) {
        String insertSQL = "INSERT INTO student_courses (student_id, course_id) VALUES (?, ?)";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL)) {
            
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, courseId);
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Student " + studentId + " enrolled in course " + courseId + " successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error enrolling student in course: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Remove a student from a course
     * @param studentId Student ID
     * @param courseId Course ID
     * @return true if removal was successful, false otherwise
     */
    public boolean removeStudentFromCourse(int studentId, int courseId) {
        String deleteSQL = "DELETE FROM student_courses WHERE student_id = ? AND course_id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
            
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, courseId);
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Student " + studentId + " removed from course " + courseId + " successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error removing student from course: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
}

