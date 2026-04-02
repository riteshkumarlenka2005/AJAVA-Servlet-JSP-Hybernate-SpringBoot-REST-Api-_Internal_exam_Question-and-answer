/*
 * Q63. Write a Servlet program to demonstrate session tracking using HttpSession.
 */

// ==========================================
// FILE 1: sessionForm.html (HTML Form)
// ==========================================
/*
<!DOCTYPE html>
<html>
<head>
    <title>Session Tracking Demo</title>               <!-- Browser tab title -->
</head>
<body>
    <h2>Session Tracking Demo</h2>

    <!-- Form to collect user data and send to SessionServlet1 -->
    <form action="SessionServlet1" method="post">
        Enter Your Name: <input type="text" name="name" /><br/><br/>
        Enter Your Email: <input type="text" name="email" /><br/><br/>
        <input type="submit" value="Submit" />
    </form>
</body>
</html>
*/

// ==========================================
// FILE 2: SessionServlet1.java (Creates and stores session data)
// ==========================================

import java.io.*;                                      // For PrintWriter
import javax.servlet.*;                                // For ServletException
import javax.servlet.http.*;                           // For HttpServlet, HttpSession
import javax.servlet.annotation.WebServlet;            // For URL mapping annotation

@WebServlet("/SessionServlet1")                        // Maps URL "/SessionServlet1" to this servlet
public class SessionServlet1 extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");          // Set response type to HTML
        PrintWriter out = response.getWriter();        // Get writer to send response

        // Retrieve form parameters
        String name = request.getParameter("name");    // Get name from form
        String email = request.getParameter("email");  // Get email from form

        // Create a new HTTP session
        // HttpSession is a server-side mechanism to track user across requests
        HttpSession session = request.getSession();

        // Store user data in session using setAttribute()
        // Data stored in session persists across multiple requests
        session.setAttribute("userName", name);        // Store name with key "userName"
        session.setAttribute("userEmail", email);      // Store email with key "userEmail"

        // Get the unique session ID assigned by the server
        String sessionId = session.getId();

        // Display session info
        out.println("<html><body>");
        out.println("<h2>Session Created Successfully!</h2>");
        out.println("<p>Session ID: " + sessionId + "</p>");       // Display session ID
        out.println("<p>Name stored: " + name + "</p>");
        out.println("<p>Email stored: " + email + "</p>");
        out.println("<br/><a href='SessionServlet2'>View Session Data</a>");  // Link to next servlet
        out.println("</body></html>");

        out.close();
    }
}

// ==========================================
// FILE 3: SessionServlet2.java (Retrieves session data)
// ==========================================
/*

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SessionServlet2")                        // Maps to URL "/SessionServlet2"
public class SessionServlet2 extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the existing session (false = don't create new session)
        HttpSession session = request.getSession(false);

        out.println("<html><body>");

        if (session != null) {
            // Retrieve data stored in session using getAttribute()
            // getAttribute() returns Object, so we cast to String
            String name = (String) session.getAttribute("userName");
            String email = (String) session.getAttribute("userEmail");

            out.println("<h2>Session Data Retrieved!</h2>");
            out.println("<p>Name: " + name + "</p>");              // Display retrieved name
            out.println("<p>Email: " + email + "</p>");            // Display retrieved email
            out.println("<p>Session ID: " + session.getId() + "</p>");
            out.println("<p>Creation Time: " + new java.util.Date(session.getCreationTime()) + "</p>");

            // Invalidate session (optional - to end session)
            // session.invalidate();
        } else {
            out.println("<h2>No active session found!</h2>");
        }

        out.println("</body></html>");
        out.close();
    }
}
*/

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Step 1 - User enters: Name = "Rahul", Email = "rahul@email.com"
 *
 * SessionServlet1 displays:
 *   Session Created Successfully!
 *   Session ID: A1B2C3D4E5F6G7H8
 *   Name stored: Rahul
 *   Email stored: rahul@email.com
 *
 * Step 2 - User clicks "View Session Data" link
 *
 * SessionServlet2 displays:
 *   Session Data Retrieved!
 *   Name: Rahul
 *   Email: rahul@email.com
 *   Session ID: A1B2C3D4E5F6G7H8
 *   Creation Time: Wed Apr 02 09:15:00 IST 2026
 *
 * Key Session Methods:
 * - request.getSession()      → Creates/gets session
 * - session.setAttribute()    → Stores data in session
 * - session.getAttribute()    → Retrieves data from session
 * - session.getId()           → Returns unique session ID
 * - session.invalidate()      → Destroys the session
 * - session.getCreationTime() → Returns session creation time
 */
