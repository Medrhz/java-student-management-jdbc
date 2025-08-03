package com.example.jdbc.dao;

import com.example.jdbc.model.Course;
import com.example.jdbc.model.Student;
import com.example.jdbc.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Course entity
 * Handles all database operations related to courses
 */
public class CourseDAO {

    /**
     * Create the courses table if it doesn't exist
     */
    public void createCourseTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS courses (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY," +
                                "title VARCHAR(255) NOT NULL," +
                                "code VARCHAR(50) NOT NULL UNIQUE" +
                                ")";
        
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            
            statement.execute(createTableSQL);
            System.out.println("Courses table created or already exists.");
            
        } catch (SQLException e) {
            System.err.println("Error creating courses table: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Create the student_courses junction table if it doesn't exist
     */
    public void createStudentCoursesTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS student_courses (" +
                                "student_id INT," +
                                "course_id INT," +
                                "PRIMARY KEY (student_id, course_id)," +
                                "FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE," +
                                "FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE" +
                                ")";
        
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            
            statement.execute(createTableSQL);
            System.out.println("Student_courses table created or already exists.");
            
        } catch (SQLException e) {
            System.err.println("Error creating student_courses table: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Add a new course to the database
     * @param course Course object to add
     * @return Generated course ID, or -1 if failed
     */
    public int addCourse(Course course) {
        String insertSQL = "INSERT INTO courses (title, code) VALUES (?, ?)";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, course.getTitle());
            preparedStatement.setString(2, course.getCode());
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                // Get the generated ID
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        course.setId(generatedId);
                        System.out.println("Course added successfully with ID: " + generatedId);
                        return generatedId;
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding course: " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1;
    }

    /**
     * Get a course by ID
     * @param id Course ID
     * @return Course object or null if not found
     */
    public Course getCourseById(int id) {
        String selectSQL = "SELECT * FROM courses WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(selectSQL)) {
            
            preparedStatement.setInt(1, id);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Course(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("code")
                    );
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting course by ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    /**
     * Get all courses from the database
     * @return List of all courses
     */
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String selectSQL = "SELECT * FROM courses";
        
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(selectSQL)) {
            
            while (resultSet.next()) {
                Course course = new Course(
                    resultSet.getInt("id"),
                    resultSet.getString("title"),
                    resultSet.getString("code")
                );
                courses.add(course);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all courses: " + e.getMessage());
            e.printStackTrace();
        }
        
        return courses;
    }

    /**
     * Update an existing course
     * @param course Course object with updated information
     * @return true if update was successful, false otherwise
     */
    public boolean updateCourse(Course course) {
        String updateSQL = "UPDATE courses SET title = ?, code = ? WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {
            
            preparedStatement.setString(1, course.getTitle());
            preparedStatement.setString(2, course.getCode());
            preparedStatement.setInt(3, course.getId());
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Course updated successfully: " + course.getTitle());
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating course: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Delete a course by ID
     * @param id Course ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteCourse(int id) {
        String deleteSQL = "DELETE FROM courses WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
            
            preparedStatement.setInt(1, id);
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Course with ID " + id + " deleted successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting course: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Get students enrolled in a course
     * @param courseId Course ID
     * @return List of students
     */
    public List<Student> getCourseStudents(int courseId) {
        List<Student> students = new ArrayList<>();
        String selectSQL = "SELECT s.id, s.name, s.email " +
                          "FROM students s " +
                          "INNER JOIN student_courses sc ON s.id = sc.student_id " +
                          "WHERE sc.course_id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(selectSQL)) {
            
            preparedStatement.setInt(1, courseId);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email")
                    );
                    students.add(student);
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting course students: " + e.getMessage());
            e.printStackTrace();
        }
        
        return students;
    }
}

