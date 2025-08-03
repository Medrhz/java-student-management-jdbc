# Student Management System - JDBC Version

This is a console-based Student Management System implemented using pure JDBC (Java Database Connectivity) for database operations.

## Features

- **Student Management**: Add, view, update, and delete students
- **Address Management**: Add addresses to students (OneToOne relationship)
- **Course Management**: Add, view, update, and delete courses
- **Enrollment Management**: Enroll students in courses (ManyToMany relationship)
- **Console Interface**: User-friendly menu-driven interface

## Database Schema

The application uses the following database tables:

### Students Table
```sql
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);
```

### Addresses Table
```sql
CREATE TABLE addresses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    street VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    zip_code VARCHAR(20) NOT NULL,
    student_id INT UNIQUE,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);
```

### Courses Table
```sql
CREATE TABLE courses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL UNIQUE
);
```

### Student_Courses Junction Table
```sql
CREATE TABLE student_courses (
    student_id INT,
    course_id INT,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);
```

## Prerequisites

1. **Java 8 or higher**
2. **MySQL Server** (version 5.7 or higher)
3. **Maven** (for dependency management)

## Setup Instructions

### 1. Database Setup

1. Install and start MySQL server
2. Create a database named `student_management_db`:
   ```sql
   CREATE DATABASE student_management_db;
   ```
3. Create a MySQL user (optional, or use root):
   ```sql
   CREATE USER 'student_user'@'localhost' IDENTIFIED BY 'password';
   GRANT ALL PRIVILEGES ON student_management_db.* TO 'student_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

### 2. Application Configuration

1. Open `src/main/java/com/example/jdbc/util/DatabaseConnection.java`
2. Update the database connection parameters:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/student_management_db?useSSL=false&serverTimezone=UTC";
   private static final String USER = "root"; // or your MySQL username
   private static final String PASSWORD = "your_password"; // your MySQL password
   ```

### 3. Build and Run

1. Navigate to the project directory:
   ```bash
   cd student-management-jdbc
   ```

2. Compile the project using Maven:
   ```bash
   mvn clean compile
   ```

3. Run the application:
   ```bash
   mvn exec:java -Dexec.mainClass="com.example.jdbc.StudentManagementApp"
   ```

   Or compile and run manually:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="com.example.jdbc.StudentManagementApp"
   ```

## Usage

When you run the application, you'll see a menu-driven interface:

```
=== Student Management System (JDBC Version) ===
Welcome to the Student Management System!

=== MAIN MENU ===
1. Student Management
2. Course Management
3. Enrollment Management
4. Display All Data
0. Exit
==================
```

### Student Management
- Add new students with name and email
- View all students or search by ID
- Update student information
- Delete students
- Add addresses to students

### Course Management
- Add new courses with title and code
- View all courses or search by ID
- Update course information
- Delete courses

### Enrollment Management
- Enroll students in courses
- Remove students from courses
- View courses for a specific student
- View students enrolled in a specific course

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/
│   │       └── example/
│   │           └── jdbc/
│   │               ├── dao/
│   │               │   ├── StudentDAO.java
│   │               │   ├── AddressDAO.java
│   │               │   └── CourseDAO.java
│   │               ├── model/
│   │               │   ├── Student.java
│   │               │   ├── Address.java
│   │               │   └── Course.java
│   │               ├── util/
│   │               │   └── DatabaseConnection.java
│   │               └── StudentManagementApp.java
│   └── resources/
└── pom.xml
```

## Key JDBC Concepts Demonstrated

1. **Connection Management**: Establishing and closing database connections
2. **Statement vs PreparedStatement**: Using PreparedStatement for parameterized queries
3. **ResultSet Processing**: Extracting data from query results
4. **Transaction Management**: Manual transaction handling
5. **Exception Handling**: Proper SQLException handling
6. **Resource Management**: Using try-with-resources for automatic resource cleanup

## Dependencies

- MySQL Connector/J 8.0.28

## Troubleshooting

### Common Issues

1. **Connection Failed**: 
   - Check if MySQL server is running
   - Verify database name, username, and password
   - Ensure the database exists

2. **ClassNotFoundException**: 
   - Make sure MySQL Connector/J is in the classpath
   - Run `mvn clean compile` to download dependencies

3. **SQLException**: 
   - Check the database schema
   - Verify table names and column names match the code

### Database Connection Test

The application includes a connection test that runs on startup. If the connection fails, check your database configuration.

## Learning Objectives

This JDBC version demonstrates:
- Raw SQL query writing and execution
- Manual object-relational mapping
- Direct database connection management
- Explicit transaction handling
- The foundation that higher-level frameworks (like Hibernate) build upon

## Next Steps

After understanding this JDBC implementation, you can:
1. Compare it with the Hibernate version to see how ORM simplifies development
2. Examine the JPA version to understand standardized persistence APIs
3. Notice the reduction in boilerplate code as you move to higher-level frameworks

