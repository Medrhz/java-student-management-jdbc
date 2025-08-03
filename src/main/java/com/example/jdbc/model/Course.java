package com.example.jdbc.model;

/**
 * Course model class representing a course entity
 */
public class Course {
    private int id;
    private String title;
    private String code;

    // Default constructor
    public Course() {
    }

    // Constructor without ID (for new courses)
    public Course(String title, String code) {
        this.title = title;
        this.code = code;
    }

    // Constructor with ID (for existing courses)
    public Course(int id, String title, String code) {
        this.id = id;
        this.title = title;
        this.code = code;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "Course{" +
               "id=" + id +
               ", title='" + title + '\'' +
               ", code='" + code + '\'' +
               '}';
    }
}

