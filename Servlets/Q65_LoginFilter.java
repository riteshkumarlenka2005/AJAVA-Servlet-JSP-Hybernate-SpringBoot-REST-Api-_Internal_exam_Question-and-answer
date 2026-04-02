/*
 * Q65. Write a Servlet Filter program to check user login using session.
 */

// ==========================================
// FILE 1: LoginServlet.java (Sets the session)
// ==========================================
/*
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        // Simple validation logic
        if(user.equals("admin") && pass.equals("1234")) {
            HttpSession session = request.getSession(); // Create session
            session.setAttribute("user", user);        // Store username in session
            response.sendRedirect("WelcomeServlet");    // Redirect to welcome page
        } else {
            response.getWriter().println("Invalid Login!");
        }
    }
}
*/

// ==========================================
// FILE 2: LoginFilter.java (The Filter Class)
// ==========================================

import java.io.*;                                      // For PrintWriter/IOException
import javax.servlet.*;                                // For Filter classes
import javax.servlet.http.*;                           // For HttpServletRequest/Response
import javax.servlet.annotation.WebFilter;             // For @WebFilter annotation

@WebFilter("/WelcomeServlet")                          // Apply filter to "/WelcomeServlet" URL
public class LoginFilter implements Filter {           // Implementing Filter interface

    // init() is called when the filter is initialized by the container
    public void init(FilterConfig fConfig) throws ServletException {
        // Initialization code if needed
    }

    // doFilter() is called every time a matching request is made
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        // Casting generic request/response to HTTP specific ones
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // Get existing session (false means don't create a new one)
        HttpSession session = req.getSession(false);

        // Check if session exists and if "user" attribute is present
        if (session != null && session.getAttribute("user") != null) {
            
            // User is logged in, pass the request to the next filter or servlet
            chain.doFilter(request, response); 
            
        } else {
            // User is NOT logged in, redirect to login page (index.html)
            PrintWriter out = res.getWriter();
            out.println("<h3 style='color:red'>Access Denied! Please login first.</h3>");
            // res.sendRedirect("index.html"); // Alternative: redirect back to home
        }
    }

    // destroy() is called when the filter is removed from service
    public void destroy() {
        // Cleanup code
    }
}

// ==========================================
// FILE 3: WelcomeServlet.java (Target Servlet)
// ==========================================
/*
@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().println("<h1>Welcome to the Secured Dashboard!</h1>");
    }
}
*/

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Case 1: User tries to access /WelcomeServlet without logging in.
 * Browser displays: Access Denied! Please login first.
 *
 * Case 2: User logs in via LoginServlet (session created), then accesses /WelcomeServlet.
 * Browser displays: Welcome to the Secured Dashboard!
 *
 * Explanation:
 * - A Filter intercepts requests before they reach the servlet.
 * - chain.doFilter() allows the request to continue.
 * - Without calling chain.doFilter(), the target servlet is never reached.
 */
