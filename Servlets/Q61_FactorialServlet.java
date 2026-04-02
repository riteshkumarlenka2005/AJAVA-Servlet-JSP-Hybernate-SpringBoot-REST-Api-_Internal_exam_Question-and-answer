/*
 * Q61. Write a Servlet to calculate factorial of a number.
 */

// ==========================================
// FILE 1: factorial.html (HTML Form)
// ==========================================
/*
<!DOCTYPE html>
<html>
<head>
    <title>Factorial Calculator</title>                <!-- Page title -->
</head>
<body>
    <h2>Factorial Calculator</h2>

    <!-- Form sends number to FactorialServlet using POST -->
    <form action="FactorialServlet" method="post">
        Enter a Number: <input type="text" name="number" /><br/><br/>
        <input type="submit" value="Calculate Factorial" />
    </form>
</body>
</html>
*/

// ==========================================
// FILE 2: FactorialServlet.java
// ==========================================

import java.io.*;                                      // For PrintWriter
import javax.servlet.*;                                // For ServletException
import javax.servlet.http.*;                           // For HttpServlet
import javax.servlet.annotation.WebServlet;            // For @WebServlet annotation

@WebServlet("/FactorialServlet")                       // Maps URL to this servlet
public class FactorialServlet extends HttpServlet {

    // doPost() handles the form submission
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set response type to HTML
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get the number entered by the user from the form
        int number = Integer.parseInt(request.getParameter("number"));

        // Variable to store the factorial result
        long factorial = 1;

        // Calculate factorial using a for loop
        // Factorial of n = n * (n-1) * (n-2) * ... * 1
        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;                 // Multiply each number from 1 to n
        }

        // Display the result in the browser
        out.println("<html><body>");
        out.println("<h2>Factorial Result</h2>");
        out.println("<p>Factorial of " + number + " = " + factorial + "</p>");
        out.println("</body></html>");

        out.close();                                   // Close the output stream
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * When user enters: 5
 *
 * Browser displays:
 *   Factorial Result
 *   Factorial of 5 = 120
 *
 * Explanation:
 *   5! = 5 × 4 × 3 × 2 × 1 = 120
 */
