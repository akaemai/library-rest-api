package com.example.library.api;

import org.springframework.web.bind.annotation.*;
import com.example.library.db.LibraryPatrons;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/patrons")
public class PatronController {

    // CREATE
    @PostMapping
    public String addPatron(@RequestBody PatronDTO patron) {
        LibraryPatrons.addPatron(
                patron.getId(),
                patron.getName(),
                patron.getPhoneNumber()
        );
        return "Patron added successfully";
    }

    // READ
    @GetMapping
    public List<PatronDTO> getAllPatrons() {
        List<PatronDTO> patrons = new ArrayList<>();

        try (Connection conn = com.example.library.db.MySQLConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, phone_number FROM patrons")) {

            while (rs.next()) {
                PatronDTO patron = new PatronDTO();
                patron.setId(rs.getInt("id"));
                patron.setName(rs.getString("name"));
                patron.setPhoneNumber(rs.getString("phone_number"));
                patrons.add(patron);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return patrons;
    }

    // UPDATE
    @PutMapping("/{id}/phone")
    public String updatePatronPhone(@PathVariable int id,
                                    @RequestParam String phone) {
        LibraryPatrons.updatePatronPhone(id, phone);
        return "Patron phone updated";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deletePatron(@PathVariable int id) {
        LibraryPatrons.deletePatron(id);
        return "Patron deleted";
    }
}
