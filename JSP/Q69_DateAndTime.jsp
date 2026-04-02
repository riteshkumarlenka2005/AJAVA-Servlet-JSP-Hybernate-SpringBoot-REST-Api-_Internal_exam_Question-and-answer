<%-- 
  Q69. Write a JSP page to display current date and time.
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Date" %>                 <%-- Import java.util.Date class --%>
<%@ page import="java.text.SimpleDateFormat" %>      <%-- Import SimpleDateFormat class for formatting --%>

<!DOCTYPE html>
<html>
<head>
    <title>Current Date & Time</title>                  <!-- Browser tab title -->
</head>
<body>
    <h2>JSP Current Date and Time</h2>

    <% 
        // Create a new Date object representing the current moment
        Date currentDate = new Date(); 
        
        // Use SimpleDateFormat to format the date for user-friendly display
        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        String formattedDate = formatter.format(currentDate);
    %>

    <p><b>Current Raw Date:</b> <%= currentDate %></p>  <%-- Display raw Date object --%>
    <p><b>Formatted Date (dd-MM-yyyy HH:mm:ss):</b> <%= formattedDate %></p> <%-- Display formatted string --%>

    <hr/>
    <h3>Explanation:</h3>
    <ul>
        <li><b>java.util.Date :</b> Represents current system time.</li>
        <li><b>SimpleDateFormat :</b> Helps show the date in a readable format.</li>
        <li><b><%= ... % > :</b> Directly prints the value in HTML.</li>
    </ul>
</body>
</html>

<%-- 
  OUTPUT:
  -------
  Browser displays:
  JSP Current Date and Time
  Current Raw Date: Thu Apr 02 09:17:15 IST 2026
  Formatted Date (dd-MM-yyyy HH:mm:ss): 02-04-2026 09:17:15
--%>
