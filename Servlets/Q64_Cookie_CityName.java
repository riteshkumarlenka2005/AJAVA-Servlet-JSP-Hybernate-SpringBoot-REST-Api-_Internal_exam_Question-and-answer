/*
 * Q64. Write a Java Servlet program to store the user's city name in a cookie
 *      and retrieve it in another servlet to display it.
 *      Use Cookie, response.addCookie(), and request.getCookies().
 */

// ==========================================
// FILE 1: cityForm.html (HTML Form)
// ==========================================
/*
<!DOCTYPE html>
<html>
<head>
    <title>City Cookie Demo</title>                    <!-- Browser tab title -->
</head>
<body>
    <h2>Enter Your City</h2>

    <!-- Form sends city name to SetCookieServlet -->
    <form action="SetCookieServlet" method="post">
        City Name: <input type="text" name="city" /><br/><br/>
        <input type="submit" value="Save City" />
    </form>
</body>
</html>
*/

// ==========================================
// FILE 2: SetCookieServlet.java (Creates and stores cookie)
// ==========================================

import java.io.*;                                      // For PrintWriter
import javax.servlet.*;                                // For Servlet API
import javax.servlet.http.*;                           // For HttpServlet, Cookie
import javax.servlet.annotation.WebServlet;            // For @WebServlet

@WebServlet("/SetCookieServlet")                       // URL mapping
public class SetCookieServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");          // Set content type
        PrintWriter out = response.getWriter();        // Get writer

        // Get the city name entered by the user
        String city = request.getParameter("city");

        // Create a Cookie object
        // Cookie constructor takes two parameters: name and value
        // "userCity" is the cookie name, city is the cookie value
        Cookie cityCookie = new Cookie("userCity", city);

        // Set the maximum age of the cookie in seconds
        // 60 * 60 = 3600 seconds = 1 hour
        cityCookie.setMaxAge(60 * 60);

        // Add the cookie to the response
        // This sends the cookie to the client's browser
        response.addCookie(cityCookie);

        // Display confirmation
        out.println("<html><body>");
        out.println("<h2>Cookie Set Successfully!</h2>");
        out.println("<p>City '" + city + "' has been stored in a cookie.</p>");
        out.println("<br/><a href='GetCookieServlet'>Retrieve Cookie</a>");
        out.println("</body></html>");

        out.close();
    }
}

// ==========================================
// FILE 3: GetCookieServlet.java (Retrieves cookie)
// ==========================================
/*

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/GetCookieServlet")                       // URL mapping for retrieval servlet
public class GetCookieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        // Get all cookies sent by the client browser
        // request.getCookies() returns an array of Cookie objects
        Cookie[] cookies = request.getCookies();

        String cityName = null;                        // Variable to hold the city value

        // Check if cookies exist
        if (cookies != null) {

            // Loop through all cookies to find our "userCity" cookie
            for (Cookie cookie : cookies) {

                // getName() returns the name of the cookie
                if (cookie.getName().equals("userCity")) {

                    // getValue() returns the value stored in the cookie
                    cityName = cookie.getValue();
                    break;                             // Found our cookie, exit loop
                }
            }
        }

        // Display the retrieved city
        if (cityName != null) {
            out.println("<h2>Cookie Retrieved!</h2>");
            out.println("<p>Your City: " + cityName + "</p>");
        } else {
            out.println("<h2>No city cookie found!</h2>");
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
 * Step 1 - User enters: Mumbai
 *
 * SetCookieServlet displays:
 *   Cookie Set Successfully!
 *   City 'Mumbai' has been stored in a cookie.
 *
 * Step 2 - User clicks "Retrieve Cookie" link
 *
 * GetCookieServlet displays:
 *   Cookie Retrieved!
 *   Your City: Mumbai
 *
 * Key Cookie Methods:
 * - new Cookie(name, value)  → Creates a new cookie
 * - cookie.setMaxAge(seconds) → Sets cookie expiration time
 * - response.addCookie(cookie) → Sends cookie to browser
 * - request.getCookies()     → Gets all cookies from browser
 * - cookie.getName()         → Returns cookie name
 * - cookie.getValue()        → Returns cookie value
 *
 * Cookie vs Session:
 * - Cookie: Stored on client browser, limited to 4KB
 * - Session: Stored on server, no size limit
 */
