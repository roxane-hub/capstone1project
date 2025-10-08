package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Student {
    private String name;
    private String course;


    public Student(String name, String course) {
        this.name = name;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void insertStudent(Connection conn) {
        String query = "INSERT INTO students (name, course) VALUES (?, ?)";


        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, this.getName());   // using current Student object
            pstmt.setString(2, this.getCourse());

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Student inserted: " + this.getName());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(Connection conn, int studentId) {
        String query = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, studentId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println(" Deleted student with ID: " + studentId);
            } else {
                System.out.println("No student found with ID: " + studentId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void updateStudent(Connection conn, int studentId, String newName, String newCourse) {
        String query = "UPDATE students SET name = ?, course = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, newName);
            pstmt.setString(2, newCourse);
            pstmt.setInt(3, studentId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Updated student ID " + studentId + " to Name: " + newName + ", Course: " + newCourse);
            } else {
                System.out.println("No student found with ID: " + studentId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
