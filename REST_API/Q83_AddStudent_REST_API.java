/*
 * Q83. Develop a REST API using Spring Boot to handle a POST request 
 *      for adding a new student. The application should include 
 *      a Student entity class, a JPA Repository, and a REST Controller.
 */

// ==========================================
// FILE 1: Student.java (Entity)
// ==========================================

import javax.persistence.*;

@Entity                                                // Marks class as a database entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    // Default Constructor
    public Student() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

// ==========================================
// FILE 2: StudentRepository.java (Repository)
// ==========================================

import org.springframework.data.jpa.repository.JpaRepository; // Interface for CRUD operations

// JpaRepository provides save(), findAll(), deleteById(), etc.
public interface StudentRepository extends JpaRepository<Student, Long> {
}

// ==========================================
// FILE 3: StudentController.java (REST Controller)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController                                         // Combination of @Controller and @ResponseBody
@RequestMapping("/api/students")                       // Base URL for the controller
public class StudentController {

    @Autowired                                         // Injects the repository bean
    private StudentRepository studentRepository;

    // POST endpoint to handle adding a new student
    @PostMapping("/add")                                // Maps POST /api/students/add
    public Student addStudent(@RequestBody Student student) {
        
        // Save the student to the database using JPA Repository
        return studentRepository.save(student);
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * HTTP Request (using Postman or cURL):
 * Method: POST
 * URL: http://localhost:8080/api/students/add
 * Body (JSON):
 *   {
 *     "name": "Arjun",
 *     "email": "arjun@example.com"
 *   }
 *
 * Server Response:
 *   HTTP/1.1 200 OK
 *   {
 *     "id": 1,
 *     "name": "Arjun",
 *     "email": "arjun@example.com"
 *   }
 *
 * Explanation:
 * - @RestController: Automatically converts Java objects to JSON.
 * - @RequestBody: Maps the JSON input body to a Java object (Student).
 * - JpaRepository: Handles database interactions (INSERT) automatically.
 */
