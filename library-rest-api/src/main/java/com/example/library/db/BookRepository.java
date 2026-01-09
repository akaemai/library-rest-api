package com.example.library.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JTextArea;

public class BookRepository {

    // CREATE
    public static void addBook(int id, String name, String author, int year) {
        String sql = "INSERT INTO books (id, name, author, year) VALUES (?, ?, ?, ?)";
        try (Connection conn = MySQLConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, author);
            ps.setInt(4, year);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public static void printAllBooks(JTextArea area) {
        area.setText(""); // clear previous
        String query = "SELECT id, name, author, year FROM books";
        try (Connection conn = MySQLConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                area.append(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("author") + " | " +
                    rs.getInt("year") + "\n"
                );
            }
        } catch (Exception e) {
            area.append("Error loading books\n");
        }
    }

    // UPDATE
    public static void updateBookYear(int id, int newYear) {
        String sql = "UPDATE books SET year = ? WHERE id = ?";
        try (Connection conn = MySQLConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newYear);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = MySQLConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
