/*
 * Q85. Create a simple MVC application for student login.
 */

// ==========================================
// FILE 1: LoginController.java (MVC Controller)
// ==========================================

import org.springframework.stereotype.Controller;    // Annotation for web MVC controller
import org.springframework.ui.Model;                  // Interface to pass data to the view
import org.springframework.web.bind.annotation.*;

@Controller                                            // Marks this class as an MVC Controller
public class LoginController {

    // 1. Display Login Page (GET /login)
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";                                // Returns the view name "login.html"
    }

    // 2. Process Login Request (POST /login)
    @PostMapping("/login")
    public String processLogin(@RequestParam String username, 
                               @RequestParam String password, 
                               Model model) {

        // Simple hardcoded login logic
        if ("admin".equals(username) && "password123".equals(password)) {
            
            // Add student name to model for the success page
            model.addAttribute("name", username);
            return "welcome";                          // Redirect to "welcome.html"
        } else {
            
            // Add error message to model for the login page
            model.addAttribute("error", "Invalid username or password!");
            return "login";                             // Stay on "login.html" with error
        }
    }
}

// ==========================================
// FILE 2: login.html (Thymeleaf Template)
// ==========================================
/*
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Student Login</title>                       <!-- Page title -->
</head>
<body>
    <h2>Student Login</h2>

    <!-- Display error message if login fails -->
    <p th:if="${error}" th:text="${error}" style="color:red;"></p>

    <form th:action="@{/login}" method="post">
        Username: <input type="text" name="username" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        <button type="submit">Login</button>
    </form>
</body>
</html>
*/

// ==========================================
// FILE 3: welcome.html (Thymeleaf Template)
// ==========================================
/*
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <title>Welcome Student</title>
</head>
<body>
    <h1>Welcome, <span th:text="${name}">Student</span>!</h1>
    <p>You have successfully logged in to the portal.</p>
</body>
</html>
*/

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: User goes to http://localhost:8080/login
 *   Browser displays: Login Form (username, password)
 *
 * Case 2: User enters: admin / password123
 *   Browser displays: Welcome, admin!
 *
 * Case 3: User enters: wrong / wrong
 *   Browser displays: "Invalid username or password!" error message.
 *
 * Explanation:
 * - @Controller: Unlike @RestController, this returns the name of a view/template.
 * - Model: Used to transfer data from the controller to the HTML page (view).
 * - Thymeleaf: A modern template engine used to create dynamic HTML pages in Spring.
 * - th:text / th:if: Thymeleaf expressions for rendering dynamic content.
 */
