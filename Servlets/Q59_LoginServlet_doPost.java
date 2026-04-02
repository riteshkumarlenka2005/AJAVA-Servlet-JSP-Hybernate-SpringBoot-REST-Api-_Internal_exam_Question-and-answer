/*
 * Q59. Write a Java Servlet using doPost() to accept username and password
 *      from an HTML form. Display a message: "Welcome, <username>" in the browser.
 */

// ==========================================
// FILE 1: login.html (HTML Form)
// ==========================================
/*
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>                          <!-- Page title displayed in browser tab -->
</head>
<body>
    <h2>Login Form</h2>                                <!-- Heading for the form -->

    <!-- Form sends data via POST method to LoginServlet -->
    <form action="LoginServlet" method="post">

        <!-- Input field for username -->
        Username: <input type="text" name="username" /><br/><br/>

        <!-- Input field for password (hidden characters) -->
        Password: <input type="password" name="password" /><br/><br/>

        <!-- Submit button to send the form data -->
        <input type="submit" value="Login" />
    </form>
</body>
</html>
*/

// ==========================================
// FILE 2: LoginServlet.java (Servlet)
// ==========================================

import java.io.*;                                      // Importing I/O classes for PrintWriter
import javax.servlet.*;                                // Importing Servlet API classes
import javax.servlet.http.*;                           // Importing HttpServlet classes
import javax.servlet.annotation.WebServlet;            // Importing annotation for URL mapping

@WebServlet("/LoginServlet")                           // Maps this servlet to URL "/LoginServlet"
public class LoginServlet extends HttpServlet {        // Extending HttpServlet to create a servlet

    // doPost() method handles HTTP POST requests from the form
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set the content type of the response to HTML
        response.setContentType("text/html");

        // Get the PrintWriter object to write response to the browser
        PrintWriter out = response.getWriter();

        // Retrieve the "username" parameter sent from the HTML form
        String username = request.getParameter("username");

        // Retrieve the "password" parameter sent from the HTML form
        String password = request.getParameter("password");

        // Write HTML response to the browser
        out.println("<html><body>");
        out.println("<h2>Welcome, " + username + "</h2>");  // Display welcome message with username
        out.println("</body></html>");

        out.close();                                   // Close the PrintWriter
    }
}

// ==========================================
// FILE 3: web.xml (Deployment Descriptor) - Alternative to @WebServlet annotation
// ==========================================
/*
<?xml version="1.0" encoding="UTF-8"?>
<web-app>
    <servlet>
        <servlet-name>LoginServlet</servlet-name>              <!-- Name of the servlet -->
        <servlet-class>LoginServlet</servlet-class>            <!-- Fully qualified class name -->
    </servlet>
    <servlet-mapping>
        <servlet-name>LoginServlet</servlet-name>              <!-- Maps servlet name -->
        <url-pattern>/LoginServlet</url-pattern>               <!-- URL pattern to access servlet -->
    </servlet-mapping>
</web-app>
*/

// ==========================================
// OUTPUT:
// ==========================================
/*
 * When user enters:
 *   Username: John
 *   Password: pass123
 *
 * Browser displays:
 *   Welcome, John
 */
