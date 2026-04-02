<%-- 
  Q68 & Q71. Write a JSP program demonstrating all three JSP tags: 
            scriptlet, expression, and declaration in a single page.
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Tags Demonstration</title>              <!-- Browser tab title -->
</head>
<body>
    <h2>JSP Tags Demo</h2>

    <%-- 1. Declaration Tag (<%! ... %>) --%>
    <%-- Used to define global variables and methods within the servlet class. --%>
    <%! 
        // Global variable (member variable)
        int visitCount = 0; 
        
        // Method declaration
        public String getGreeting() {
            return "Hello from Declaration Tag!";
        }
    %>

    <%-- 2. Scriptlet Tag (<% ... %>) --%>
    <%-- Used to write Java statements (executed inside the _jspService method). --%>
    <% 
        // Local variable (within _jspService method)
        visitCount++; 
        String message = "This page has been visited " + visitCount + " times.";
        
        // Output using out object from scriptlet
        out.println("<p><b>Current Status:</b> " + message + "</p>");
    %>

    <%-- 3. Expression Tag (<%= ... %>) --%>
    <%-- Used to display data directly (shorthand for out.print()). --%>
    <p><b>Method Result:</b> <%= getGreeting() %></p>
    <p><b>Static Text + Expression:</b> 10 + 20 = <%= 10 + 20 %></p>

    <hr/>
    <h3>Summary of Tags:</h3>
    <ul>
        <li><b>Declaration <%! %> :</b> Define class-level variables/methods.</li>
        <li><b>Scriptlet <% %> :</b> Execute Java blocks (multiple statements).</li>
        <li><b>Expression <%= %> :</b> Output values directly to HTML.</li>
    </ul>
</body>
</html>

<%-- 
  OUTPUT:
  -------
  Browser displays:
  JSP Tags Demo
  Current Status: This page has been visited 1 times.
  Method Result: Hello from Declaration Tag!
  Static Text + Expression: 10 + 20 = 30
--%>
