/*
 * Q87. Create a Book API with fields: id, title, author. 
 *      Add APIs to add a book, get all books, and find books by author.
 *      Use Spring Boot, JPA (findByAuthor), and Lombok.
 */

// ==========================================
// FILE 1: Book.java (Entity with Lombok)
// ==========================================

import lombok.*;                                      // Lombok for boilerplate
import javax.persistence.*;

@Entity                                                // Marks as database entity
@Data                                                  // Generates getters, setters, etc.
@NoArgsConstructor                                     // Generates default constructor
@AllArgsConstructor                                    // Generates constructor with all fields
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
}

// ==========================================
// FILE 2: BookRepository.java (Repository)
// ==========================================

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Q87: JPA query method to find books by author name
    // Spring generates the SQL (SELECT * FROM book WHERE author = ?) automatically
    List<Book> findByAuthor(String author);
}

// ==========================================
// FILE 3: BookController.java (REST Controller)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController                                         // Combination of @Controller and @ResponseBody
@RequestMapping("/api/books")                          // Base URL for the controller
public class BookController {

    @Autowired                                         // Injects the repository bean
    private BookRepository bookRepository;

    // 1. Add a Book (POST /api/books/)
    @PostMapping("/")
    public Book addBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    // 2. Get All Books (GET /api/books/)
    @GetMapping("/")
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // 3. Find Books by Author (GET /api/books/search?author=...)
    @GetMapping("/search")
    public List<Book> getBooksByAuthor(@RequestParam String author) {
        return bookRepository.findByAuthor(author);
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: Add a Book (POST /api/books/)
 *   Body: { "title": "Java Programming", "author": "Kamala" }
 *   Output: HTTP 200 OK with the book JSON.
 *
 * Case 2: Get All Books (GET /api/books/)
 *   Output: List containing all books in the database.
 *
 * Case 3: Search by Author (GET /api/books/search?author=Kamala)
 *   Output: List of books written by "Kamala".
 *
 * Explanation:
 * - Lombok @Data: Reduces code by automatically generating methods like getAuthor(), setAuthor(), etc.
 * - findByAuthor(): A custom finder method based on field name, handled by Spring Data JPA.
 * - @RequestParam: Handles query parameters like ?author=Kamala.
 */
