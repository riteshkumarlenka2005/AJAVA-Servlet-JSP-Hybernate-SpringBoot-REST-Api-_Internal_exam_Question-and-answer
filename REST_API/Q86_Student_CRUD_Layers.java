/*
 * Q86. Develop a Spring Boot REST API to perform CRUD operations 
 *      on Student entity using Controller, Service, and Repository layers.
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
    private String department;

    // Default Constructor
    public Student() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}

// ==========================================
// FILE 2: StudentRepository.java (Repository Layer)
// ==========================================

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository                                             // Marks as a data access component
public interface StudentRepository extends JpaRepository<Student, Long> {
}

// ==========================================
// FILE 3: StudentService.java (Service Layer Interface)
// ==========================================

import java.util.List;

public interface StudentService {
    Student saveStudent(Student student);              // Create
    List<Student> getAllStudents();                    // Read
    Student getStudentById(Long id);                   // Read one
    Student updateStudent(Long id, Student student);    // Update
    void deleteStudent(Long id);                        // Delete
}

// ==========================================
// FILE 4: StudentServiceImpl.java (Service Implementation Layer)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service                                               // Marks as a business logic component
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(student.getName());
            existing.setDepartment(student.getDepartment());
            return studentRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}

// ==========================================
// FILE 5: StudentController.java (Controller Layer)
// ==========================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController                                         // Combination of @Controller and @ResponseBody
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;             // Dependency injected via @Autowired

    // Create - POST /api/students
    @PostMapping("/")
    public Student createStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // Read All - GET /api/students
    @GetMapping("/")
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }

    // Read One - GET /api/students/{id}
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // Update - PUT /api/students/{id}
    @PutMapping("/{id}")
    public Student editStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // Delete - DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public String removeStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted with ID: " + id;
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * HTTP Operations:
 * 1. POST http://localhost:8080/api/students/
 *    Body: { "name": "Meera", "department": "Biology" }
 *    Result: HTTP 200 OK with the new student record.
 * 
 * 2. GET http://localhost:8080/api/students/
 *    Result: List of all students in the database.
 * 
 * 3. PUT http://localhost:8080/api/students/1
 *    Body: { "name": "Meera Shah", "department": "Biology" }
 *    Result: The record with ID 1 will be updated.
 * 
 * 4. DELETE http://localhost:8080/api/students/1
 *    Result: "Student deleted with ID: 1" message.
 *
 * Explanation:
 * - Layered Architecture: Separate responsibilities into Controller (API), Service (Logic), and Repository (Data).
 * - JpaRepository: Provides out-of-the-box methods for DB operations.
 * - @Service: Holds the business logic of the application.
 * - @RestController: Exposes the logic as a RESTful web service.
 */
