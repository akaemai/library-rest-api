package com.example.library.api;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.library.db.BookRepository;


@RestController
@RequestMapping("/api/books")
public class BookController {

    // CREATE
    @PostMapping
    public String addBook(@RequestBody BookDTO book) {
        BookRepository.addBook(
                book.getId(),
                book.getName(),
                book.getAuthor(),
                book.getYear()
        );
        return "Book added successfully";
    }

    // UPDATE
    @PutMapping("/{id}/year")
    public String updateBookYear(@PathVariable int id,
                                 @RequestParam int year) {
        BookRepository.updateBookYear(id, year);
        return "Book year updated";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        BookRepository.deleteBook(id);
        return "Book deleted";
    }
 // READ - Get all books
    @GetMapping
    public List<BookDTO> getAllBooks() {
        List<BookDTO> books = new ArrayList<>();

        try (Connection conn = com.example.library.db.MySQLConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, author, year FROM books")) {

            while (rs.next()) {
                BookDTO book = new BookDTO();
                book.setId(rs.getInt("id"));
                book.setName(rs.getString("name"));
                book.setAuthor(rs.getString("author"));
                book.setYear(rs.getInt("year"));
                books.add(book);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return books;
    }

}

