/*
 * Q62. Write a Java Servlet using doPost() to accept username and password.
 */

// ==========================================
// FILE 1: loginForm.html (HTML Form)
// ==========================================
/*
<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>                          <!-- Title shown in browser tab -->
</head>
<body>
    <h2>User Login Form</h2>

    <!-- Form uses POST method for secure data transmission -->
    <!-- POST hides data from URL unlike GET method -->
    <form action="UserLoginServlet" method="post">

        <!-- Label and input for username -->
        Username: <input type="text" name="username" required /><br/><br/>

        <!-- Label and input for password (masked input) -->
        Password: <input type="password" name="password" required /><br/><br/>

        <!-- Submit button triggers form submission -->
        <input type="submit" value="Login" />
    </form>
</body>
</html>
*/

// ==========================================
// FILE 2: UserLoginServlet.java
// ==========================================

import java.io.*;                                      // For input/output operations (PrintWriter)
import javax.servlet.*;                                // For Servlet API (ServletException)
import javax.servlet.http.*;                           // For HTTP-specific servlet classes
import javax.servlet.annotation.WebServlet;            // For @WebServlet annotation

@WebServlet("/UserLoginServlet")                       // Annotation to map URL pattern to this servlet
public class UserLoginServlet extends HttpServlet {    // Inheriting HttpServlet class

    // doPost() method is called when form submits data via POST method
    // POST is preferred over GET for sensitive data like passwords
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set the MIME type of the response to HTML
        response.setContentType("text/html");

        // Get PrintWriter to send HTML response to the client browser
        PrintWriter out = response.getWriter();

        // request.getParameter() retrieves form data by the "name" attribute
        String username = request.getParameter("username");  // Gets value of input named "username"
        String password = request.getParameter("password");  // Gets value of input named "password"

        // Start writing HTML response
        out.println("<html><body>");

        // Simple validation: check if both fields are not empty
        if (username != null && password != null &&
            !username.isEmpty() && !password.isEmpty()) {

            // If valid, display welcome message with the username
            out.println("<h2>Login Successful!</h2>");
            out.println("<p>Welcome, " + username + "!</p>");
            out.println("<p>You have logged in successfully.</p>");

        } else {
            // If invalid, show error message
            out.println("<h2>Login Failed!</h2>");
            out.println("<p>Please enter both username and password.</p>");
        }

        out.println("</body></html>");
        out.close();                                   // Close the writer to flush the response
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1 - User enters Username: Admin, Password: admin123
 *   Browser displays:
 *     Login Successful!
 *     Welcome, Admin!
 *     You have logged in successfully.
 *
 * Case 2 - User leaves fields empty
 *   Browser displays:
 *     Login Failed!
 *     Please enter both username and password.
 *
 * Key Concepts:
 * - doPost() is used for form submissions with sensitive data
 * - request.getParameter() fetches form field values
 * - response.setContentType() sets the response MIME type
 * - PrintWriter writes the HTML response to the browser
 */
