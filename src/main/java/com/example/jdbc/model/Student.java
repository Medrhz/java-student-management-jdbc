package com.example.jdbc.model;

/**
 * Student model class representing a student entity
 */
public class Student {
    private int id;
    private String name;
    private String email;
    private Address address;

    // Default constructor
    public Student() {
    }

    // Constructor without ID (for new students)
    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Constructor with ID (for existing students)
    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Constructor with address
    public Student(String name, String email, Address address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // Full constructor
    public Student(int id, String name, String email, Address address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", email='" + email + '\'' +
               ", address=" + (address != null ? address.toString() : "null") +
               '}';
    }
}

