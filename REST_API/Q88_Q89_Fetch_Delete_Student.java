/*
 * Q88. Write a REST API to fetch all students.
 * Q89. Write a REST API to delete student by ID.
 */

// ==========================================
// FILE 1: Student.java (Entity)
// ==========================================

import javax.persistence.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String course;

    // Default Constructor
    public Student() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}

// ==========================================
// FILE 2: StudentRepository.java (Repository)
// ==========================================

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}

// ==========================================
// FILE 3: StudentController.java (REST Controller)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Q88: REST API to fetch all students
    // GET http://localhost:8080/api/students/
    @GetMapping("/")
    public List<Student> getAllStudents() {
        
        // Returns a list of all Student objects from the database
        return studentRepository.findAll();
    }

    // Q89: REST API to delete student by ID
    // DELETE http://localhost:8080/api/students/{id}
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        
        // Check if student exists before deleting
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);          // Delete record from database
            return "Student with ID " + id + " has been deleted.";
        } else {
            return "Student ID " + id + " not found!";
        }
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: Fetch All Students (GET /api/students/)
 *   Input: (Request to database)
 *   Output: JSON Array [ { "id": 1, "name": "Ravi", "course": "CS" }, ... ]
 *
 * Case 2: Delete Student (DELETE /api/students/1)
 *   Input: ID = 1
 *   Output: "Student with ID 1 has been deleted."
 *
 * Explanation:
 * - findAll(): Standard method in JpaRepository to retrieve all records.
 * - deleteById(): Standard method to remove a record by its Primary Key.
 * - @PathVariable: Extracts the {id} value from the URL.
 */
