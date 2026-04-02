<%-- 
  Q70. Create a JSP page using scriptlet tags to print numbers from 1 to 10.
       Explain why scriptlets are discouraged in modern JSP.
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Number Print</title>                  <!-- Browser tab title -->
</head>
<body>
    <h2>Numbers 1 to 10 (Using Scriptlets)</h2>

    <% 
        // JSP Scriptlet tag (<% ... % >)
        // A for-loop to iterate through 1 to 10
        for (int i = 1; i <= 10; i++) {
            
            // out.print() writes the value to the response stream
            out.print("<b>Number:</b> " + i + " <br/>");
        }
    %>

    <hr/>
    <h3>Why Scriptlets are Discouraged in Modern JSP?</h3>
    <p>Scriptlets (Java code inside JSP files) are considered a "bad practice" for several reasons:</p>
    <ul>
        <li><b>Mixing Code & UI:</b> It breaks the MVC (Model-View-Controller) architecture by mixing business logic with presentation. This makes the code hard to read and maintain.</li>
        <li><b>Maintenance Hurdles:</b> When the Java code logic changes, a designer who is only familiar with HTML/CSS may struggle to manage the page.</li>
        <li><b>Poor Reusability:</b> Java code within a Scriptlet cannot be reused in another page easily. It's better to use Beans or custom tag libraries.</li>
        <li><b>Lack of IDE Support:</b> Compilation errors in JSP are often harder to debug than errors in pure Java classes.</li>
        <li><b>Modern Alternatives:</b> Modern JSP development uses **JSTL (JSP Standard Tag Library)** and **EL (Expression Language)** which provide a cleaner, tag-based way to handle logic.</li>
    </ul>

    <p><b>Better alternative example (EL):</b> 
       Instead of <code><% out.print(user.getName()); %></code>, use <code>${user.name}</code>.
    </p>

</body>
</html>

<%-- 
  OUTPUT:
  -------
  Browser displays:
  Numbers 1 to 10 (Using Scriptlets)
  Number: 1
  Number: 2
  ...
  Number: 10
--%>
