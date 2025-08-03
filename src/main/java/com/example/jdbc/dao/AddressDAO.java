package com.example.jdbc.dao;

import com.example.jdbc.model.Address;
import com.example.jdbc.util.DatabaseConnection;

import java.sql.*;

/**
 * Data Access Object for Address entity
 * Handles all database operations related to addresses
 */
public class AddressDAO {

    /**
     * Create the addresses table if it doesn't exist
     */
    public void createAddressTable() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS addresses (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY," +
                                "street VARCHAR(255) NOT NULL," +
                                "city VARCHAR(255) NOT NULL," +
                                "zip_code VARCHAR(20) NOT NULL," +
                                "student_id INT UNIQUE," +
                                "FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE" +
                                ")";
        
        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {
            
            statement.execute(createTableSQL);
            System.out.println("Addresses table created or already exists.");
            
        } catch (SQLException e) {
            System.err.println("Error creating addresses table: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Add a new address to the database
     * @param address Address object to add
     * @return Generated address ID, or -1 if failed
     */
    public int addAddress(Address address) {
        String insertSQL = "INSERT INTO addresses (street, city, zip_code, student_id) VALUES (?, ?, ?, ?)";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setString(2, address.getCity());
            preparedStatement.setString(3, address.getZipCode());
            preparedStatement.setInt(4, address.getStudentId());
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                // Get the generated ID
                try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        address.setId(generatedId);
                        System.out.println("Address added successfully with ID: " + generatedId);
                        return generatedId;
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error adding address: " + e.getMessage());
            e.printStackTrace();
        }
        
        return -1;
    }

    /**
     * Get an address by ID
     * @param id Address ID
     * @return Address object or null if not found
     */
    public Address getAddressById(int id) {
        String selectSQL = "SELECT * FROM addresses WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(selectSQL)) {
            
            preparedStatement.setInt(1, id);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Address(
                        resultSet.getInt("id"),
                        resultSet.getString("street"),
                        resultSet.getString("city"),
                        resultSet.getString("zip_code"),
                        resultSet.getInt("student_id")
                    );
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting address by ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    /**
     * Get an address by student ID
     * @param studentId Student ID
     * @return Address object or null if not found
     */
    public Address getAddressByStudentId(int studentId) {
        String selectSQL = "SELECT * FROM addresses WHERE student_id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(selectSQL)) {
            
            preparedStatement.setInt(1, studentId);
            
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Address(
                        resultSet.getInt("id"),
                        resultSet.getString("street"),
                        resultSet.getString("city"),
                        resultSet.getString("zip_code"),
                        resultSet.getInt("student_id")
                    );
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting address by student ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }

    /**
     * Update an existing address
     * @param address Address object with updated information
     * @return true if update was successful, false otherwise
     */
    public boolean updateAddress(Address address) {
        String updateSQL = "UPDATE addresses SET street = ?, city = ?, zip_code = ? WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(updateSQL)) {
            
            preparedStatement.setString(1, address.getStreet());
            preparedStatement.setString(2, address.getCity());
            preparedStatement.setString(3, address.getZipCode());
            preparedStatement.setInt(4, address.getId());
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Address updated successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error updating address: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Delete an address by ID
     * @param id Address ID to delete
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteAddress(int id) {
        String deleteSQL = "DELETE FROM addresses WHERE id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
            
            preparedStatement.setInt(1, id);
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Address with ID " + id + " deleted successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting address: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }

    /**
     * Delete an address by student ID
     * @param studentId Student ID
     * @return true if deletion was successful, false otherwise
     */
    public boolean deleteAddressByStudentId(int studentId) {
        String deleteSQL = "DELETE FROM addresses WHERE student_id = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(deleteSQL)) {
            
            preparedStatement.setInt(1, studentId);
            
            int affectedRows = preparedStatement.executeUpdate();
            
            if (affectedRows > 0) {
                System.out.println("Address for student " + studentId + " deleted successfully.");
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Error deleting address by student ID: " + e.getMessage());
            e.printStackTrace();
        }
        
        return false;
    }
}

