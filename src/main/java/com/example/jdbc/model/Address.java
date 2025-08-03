package com.example.jdbc.model;

/**
 * Address model class representing an address entity
 */
public class Address {
    private int id;
    private String street;
    private String city;
    private String zipCode;
    private int studentId; // Foreign key to student

    // Default constructor
    public Address() {
    }

    // Constructor without ID (for new addresses)
    public Address(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }

    // Constructor with ID (for existing addresses)
    public Address(int id, String street, String city, String zipCode) {
        this.id = id;
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }

    // Constructor with student ID
    public Address(String street, String city, String zipCode, int studentId) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
        this.studentId = studentId;
    }

    // Full constructor
    public Address(int id, String street, String city, String zipCode, int studentId) {
        this.id = id;
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
        this.studentId = studentId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "Address{" +
               "id=" + id +
               ", street='" + street + '\'' +
               ", city='" + city + '\'' +
               ", zipCode='" + zipCode + '\'' +
               ", studentId=" + studentId +
               '}';
    }
}

