/*
 * Q90. Write a Spring Boot API with validation (@Valid).
 */

// ==========================================
// FILE 1: UserDetail.java (Entity/DTO with Validation)
// ==========================================

import javax.persistence.*;
import javax.validation.constraints.*;               // Import validation constraints

@Entity
public class UserDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Q90: Validation Annotations
    @NotNull(message = "Username cannot be null")     // Ensures name is not null
    @Size(min = 3, message = "Username must be at least 3 characters") // Name length check
    private String username;

    @Email(message = "Email should be valid")          // Validates email format
    private String email;

    @Min(value = 18, message = "Age must be at least 18") // Minimum numeric value check
    private int age;

    // Default Constructor
    public UserDetail() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}

// ==========================================
// FILE 2: UserDetailController.java (REST Controller)
// ==========================================

import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;                        // For @Valid annotation

@RestController
@RequestMapping("/api/users")
public class UserDetailController {

    // Q90: @Valid annotation triggers validation checks for the request body
    // If validation fails, Spring returns a 400 Bad Request error.
    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserDetail user) {
        
        // This code only runs if the incoming 'user' object passes all validation checks
        return "User registration successful for: " + user.getUsername();
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: Valid Input (POST /api/users/register)
 *   Body: { "username": "JohnDoe", "email": "john@email.com", "age": 25 }
 *   Output: HTTP 200 OK - "User registration successful for: JohnDoe"
 *
 * Case 2: Invalid Input (POST /api/users/register)
 *   Body: { "username": "Jo", "email": "not-an-email", "age": 10 }
 *   Output: HTTP 400 Bad Request
 *   JSON Response Body: { "username": "Username must be at least 3 characters", 
 *                         "email": "Email should be valid", 
 *                         "age": "Age must be at least 18" }
 *
 * Explanation:
 * - @Valid: Automatically validates the 'user' object based on annotations.
 * - @NotNull/@Size/@Email/@Min: Provided by Hibernate Validator (Spring Boot Starter Validation).
 * - Automatic Error Response: Spring Boot handles validation errors by mapping them to 400 Bad Request.
 */
