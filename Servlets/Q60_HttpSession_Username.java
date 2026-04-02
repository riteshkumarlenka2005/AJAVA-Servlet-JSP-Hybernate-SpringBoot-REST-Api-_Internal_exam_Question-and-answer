/*
 * Q60. Write a Java Servlet program using HttpSession to store a username from
 *      a form and retrieve it in another servlet. Display the message: "Welcome to the world".
 */

// ==========================================
// FILE 1: sessionForm.html (HTML Form)
// ==========================================
/*
<!DOCTYPE html>
<html>
<head>
    <title>Session Form</title>                        <!-- Page title -->
</head>
<body>
    <h2>Enter Your Name</h2>

    <!-- Form sends data to FirstServlet using POST method -->
    <form action="FirstServlet" method="post">
        Username: <input type="text" name="username" /><br/><br/>
        <input type="submit" value="Submit" />
    </form>
</body>
</html>
*/

// ==========================================
// FILE 2: FirstServlet.java (Stores username in session)
// ==========================================

import java.io.*;                                      // For PrintWriter and I/O operations
import javax.servlet.*;                                // For ServletException
import javax.servlet.http.*;                           // For HttpServlet, HttpSession
import javax.servlet.annotation.WebServlet;            // For @WebServlet annotation

@WebServlet("/FirstServlet")                           // URL mapping for this servlet
public class FirstServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response content type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the username from the form
        String username = request.getParameter("username");

        // Create a new HttpSession or get the existing one
        // getSession(true) creates a new session if one doesn't exist
        HttpSession session = request.getSession(true);

        // Store the username in the session with attribute name "user"
        session.setAttribute("user", username);

        // Display confirmation and provide link to second servlet
        out.println("<html><body>");
        out.println("<h2>Username stored in session!</h2>");
        out.println("<a href='SecondServlet'>Go to Second Servlet</a>");  // Link to retrieve data
        out.println("</body></html>");

        out.close();
    }
}

// ==========================================
// FILE 3: SecondServlet.java (Retrieves username from session)
// ==========================================
/*

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SecondServlet")                          // URL mapping for second servlet
public class SecondServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the existing session (false = don't create new if not exists)
        HttpSession session = request.getSession(false);

        // Retrieve the username stored by FirstServlet
        String username = (String) session.getAttribute("user");

        // Display the welcome message
        out.println("<html><body>");
        out.println("<h2>Welcome to the world, " + username + "!</h2>");
        out.println("</body></html>");

        out.close();
    }
}
*/

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Step 1 - User enters: John in the form
 * Step 2 - FirstServlet displays: "Username stored in session!"
 * Step 3 - User clicks link to SecondServlet
 * Step 4 - SecondServlet displays: "Welcome to the world, John!"
 *
 * Explanation:
 * - HttpSession allows data to persist across multiple requests
 * - setAttribute() stores data, getAttribute() retrieves data
 * - Session is maintained using JSESSIONID cookie automatically
 */
