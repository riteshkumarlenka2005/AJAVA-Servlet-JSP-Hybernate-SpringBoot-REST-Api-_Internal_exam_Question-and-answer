/*
 * Q91. Write a Spring Boot API with exception handling.
 */

// ==========================================
// FILE 1: StudentNotFoundException.java (Custom Exception)
// ==========================================

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Q91: Define a custom exception to handle cases when a student isn't found
@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

// ==========================================
// FILE 2: GlobalExceptionHandler.java (Controller Advice)
// ==========================================

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestControllerAdvice                                   // Marks as a global exception handler
public class GlobalExceptionHandler {

    // Q91: Single Exception Handling Method
    // Catches 'StudentNotFoundException' and returns a structured JSON error result
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Object> handleNotFound(StudentNotFoundException ex) {
        
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", new Date());
        body.put("status", HttpStatus.NOT_FOUND.value());
        body.put("error", "Resource Not Found");
        body.put("message", ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    // Generic Exception Handler for all other runtime errors
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneral(Exception ex) {
        
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", new Date());
        body.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        body.put("message", "An unexpected error occurred: " + ex.getMessage());

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

// ==========================================
// FILE 3: StudentController.java (REST Controller)
// ==========================================

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // Simulating a case that throws an exception
    // GET http://localhost:8080/api/students/{id}
    @GetMapping("/{id}")
    public String getStudent(@PathVariable Long id) {
        
        // Simulating data not found
        if (id != 101) {
            
            // Q91: Throw the custom exception
            throw new StudentNotFoundException("Student with ID " + id + " does not exist in the records.");
        }
        
        return "Student Found with ID: 101";
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: Student not found (GET /api/students/5)
 *   Status: 404 NOT FOUND
 *   Output: {
 *             "timestamp": "Thu Apr 02 09:30:00 IST 2026",
 *             "status": 404,
 *             "error": "Resource Not Found",
 *             "message": "Student with ID 5 does not exist in the records."
 *           }
 *
 * Case 2: Success (GET /api/students/101)
 *   Status: 200 OK
 *   Output: "Student Found with ID: 101"
 *
 * Explanation:
 * - @RestControllerAdvice: This annotation allows handling exceptions globally across multiple controllers.
 * - @ExceptionHandler: Specifies which exception this particular method should catch and handle.
 * - Custom Exceptions: Creating specialized classes (StudentNotFoundException) makes error handling cleaner.
 * - ResponseEntity: Returns a custom JSON body and a specific HTTP status code for errors.
 */
