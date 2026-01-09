package com.example.library.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JTextArea;

public class LibraryPatrons {

    // CREATE
    public static void addPatron(int id, String name, String phone) {
        String sql = "INSERT INTO patrons (id, name, phone_number) VALUES (?, ?, ?)";
        try (Connection conn = MySQLConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, phone);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public static void printAllPatrons(JTextArea area) {
        area.setText(""); // clear previous
        String query = "SELECT id, name, phone_number FROM patrons";
        try (Connection conn = MySQLConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                area.append(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("phone_number") + "\n"
                );
            }
        } catch (Exception e) {
            area.append("Error loading patrons\n");
        }
    }

    // UPDATE
    public static void updatePatronPhone(int id, String newPhone) {
        String sql = "UPDATE patrons SET phone_number = ? WHERE id = ?";
        try (Connection conn = MySQLConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPhone);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deletePatron(int id) {
        String sql = "DELETE FROM patrons WHERE id = ?";
        try (Connection conn = MySQLConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
