# Week 5 Notes

# 1. Session Tracking Mechanisms

## 1.1 Why Session Tracking is Needed

HTTP is a **stateless protocol**.

Each request is independent. The server does not remember:

- Login status
- User preferences
- Shopping cart data

Therefore, session tracking is required to maintain user state across multiple requests.

---

## 1.2 Definition of Session

A **session** represents a logical conversation between a client and a server over multiple HTTP requests.

Each user has a unique session identified by a **Session ID**.

---

## 1.3 Session Tracking Techniques

1. Cookies
2. HttpSession
3. URL Rewriting
4. Hidden Fields

---

# 2. Cookies

## 2.1 Definition

A Cookie is a small piece of data stored on the client’s browser.

The browser automatically sends cookies with every request to the same server.

---

## 2.2 Cookie Lifecycle

1. Server creates cookie
2. Browser stores cookie
3. Browser sends cookie with future requests
4. Server reads cookie

---

## 2.3 Creating a Cookie

```
Cookiecookie=newCookie("username","John");
res.addCookie(cookie);
```

---

## 2.4 Reading Cookies

```
Cookie[]cookies=req.getCookies();

if (cookies!=null) {
for (Cookiec :cookies) {
if (c.getName().equals("username")) {
out.println("Welcome "+c.getValue());
        }
    }
}
```

---

## 2.5 Advantages and Limitations

Advantages:

- Simple to implement
- No server memory required

Limitations:

- Less secure
- Can be disabled by browser
- Size limit (~4KB)

---

# 3. HttpSession

## 3.1 Definition

`HttpSession` is a server-side object used to store user-specific data.

It is managed by the Servlet Container.

---

## 3.2 Creating / Retrieving Session

```
HttpSessionsession=req.getSession();
```

---

## 3.3 Storing Data

```
session.setAttribute("user","John");
```

---

## 3.4 Retrieving Data

```
Stringuser= (String)session.getAttribute("user");
```

---

## 3.5 Invalidating Session

```
session.invalidate();
```

---

## 3.6 Checking Existing Session

```
HttpSessionsession=req.getSession(false);
```

If no session exists, it returns null.

---

## 3.7 Where Is Session Stored?

On the server (in memory).

The browser only stores the session ID.

---

# 4. URL Rewriting

## 4.1 Definition

URL rewriting appends session information directly to the URL.

Example:

```
profile?user=John
```

---

## 4.2 Example

```
out.println("<a href='profile?user=John'>Go to Profile</a>");
```

Retrieving parameter:

```
Stringuser=req.getParameter("user");
```

---

## 4.3 Limitations

- Visible in browser
- Not secure
- Not suitable for sensitive data

---

# 5. Hidden Fields

## 5.1 Definition

Hidden fields pass data through HTML forms without displaying it.

---

## 5.2 Example

```
<formaction="next"method="post">
<inputtype="hidden"name="user"value="John">
<inputtype="submit">
</form>
What is this?
```

Retrieving:

```
Stringuser=req.getParameter("user");
```

---

## 5.3 Limitation

Works only within form submission.

---

# 6. Servlet Chaining

## 6.1 Definition

Servlet chaining is the process of forwarding or redirecting a request from one servlet to another.

---

## 6.2 Forward (Server-Side)

```
RequestDispatcherrd=req.getRequestDispatcher("second");
rd.forward(req,res);
```

- URL remains unchanged
- Same request object used

---

## 6.3 Redirect (Client-Side)

```
res.sendRedirect("second");
```

- URL changes
- New request generated

---

## 6.4 Comparison

| Forward | Redirect |
| --- | --- |
| Server-side | Client-side |
| URL unchanged | URL changes |
| Same request | New request |

---

# 7. Filters

## 7.1 Definition

A Filter intercepts requests and responses before they reach the servlet.

Used for:

- Authentication
- Logging
- Validation

---

## 7.2 Filter Lifecycle

1. init()
2. doFilter()
3. destroy()

---

## 7.3 Example Filter

```
importjavax.servlet.*;
importjavax.servlet.http.*;
importjava.io.*;

publicclassAuthFilterimplementsFilter {

publicvoiddoFilter(ServletRequestrequest,
ServletResponseresponse,
FilterChainchain)
throwsIOException,ServletException {

HttpServletRequestreq= (HttpServletRequest)request;
HttpSessionsession=req.getSession(false);

if (session!=null&&session.getAttribute("user")!=null) {
chain.doFilter(request,response);
        }else {
            ((HttpServletResponse)response).sendRedirect("login.html");
        }
    }
}
```

---

## 7.4 Important Concept

`chain.doFilter()` must be called to continue request processing.

---

# 8. Listeners

## 8.1 Definition

Listeners respond to specific lifecycle events in a web application.

---

## 8.2 ServletContextListener

Triggered when application starts or stops.

```
importjavax.servlet.*;

publicclassAppListenerimplementsServletContextListener {

publicvoidcontextInitialized(ServletContextEventsce) {
System.out.println("Application Started");
    }

publicvoidcontextDestroyed(ServletContextEventsce) {
System.out.println("Application Stopped");
    }
}
```

---

## 8.3 HttpSessionListener

Triggered when session is created or destroyed.

```
importjavax.servlet.http.*;

publicclassSessionListenerimplementsHttpSessionListener {

publicvoidsessionCreated(HttpSessionEventse) {
System.out.println("Session Created");
    }

publicvoidsessionDestroyed(HttpSessionEventse) {
System.out.println("Session Destroyed");
    }
}
```

---

# 9. ServletConfig and ServletContext

---

## 9.1 ServletConfig

Used to pass initialization parameters to a specific servlet.

```
publicvoidinit(ServletConfigconfig)throws ServletException {
Stringvalue=config.getInitParameter("key");
}
```

---

## 9.2 ServletContext

Represents the entire web application.

Used for:

- Sharing data across servlets
- Reading global parameters

```
ServletContextcontext=getServletContext();
context.setAttribute("count",10);
```

---

# 10. Annotation-Based Configuration

Instead of web.xml, annotations can be used.

---

## 10.1 @WebServlet

```
@WebServlet("/hello")
publicclassHelloServletextendsHttpServlet {
}
```

---

## 10.2 @WebFilter

```
@WebFilter("/dashboard")
publicclassAuthFilterimplementsFilter {
}
```

---

## 10.3 @WebListener

```
@WebListener
publicclassAppListenerimplementsServletContextListener {
}
```

---

# 11. Authentication and Authorization Basics

---

## Authentication

Verifying user identity.

Example:

Username + Password validation.

---

## Authorization

Determining access rights after authentication.

Example:

Admin vs User dashboard.

---

## Basic Login Flow Using Session

```
Stringuser=req.getParameter("user");
Stringpass=req.getParameter("pass");

if (user.equals("admin")&&pass.equals("123")) {
HttpSessionsession=req.getSession();
session.setAttribute("user",user);
res.sendRedirect("dashboard");
}
```

Logout:

```
session.invalidate();
```