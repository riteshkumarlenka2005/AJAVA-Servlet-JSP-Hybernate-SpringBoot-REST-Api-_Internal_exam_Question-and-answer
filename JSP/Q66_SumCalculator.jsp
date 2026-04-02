<%-- 
  Q66. Write a JSP page to calculate sum of two numbers 
       entered by the user using request parameters.
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Sum Calculator</title>                  <!-- Browser tab title -->
</head>
<body>
    <h2>Sum of Two Numbers</h2>

    <!-- HTML Form to accept two numbers -->
    <form action="Q66_SumCalculator.jsp" method="get">
        Number 1: <input type="text" name="num1" /><br/><br/>
        Number 2: <input type="text" name="num2" /><br/><br/>
        <input type="submit" value="Calculate Sum" />
    </form>

    <hr/> <!-- Horizontal line to separate form and result -->

    <% 
        // JSP Scriptlet tag (<% ... % >) to write Java logic
        
        // Retrieve values from request parameters using request.getParameter()
        String n1 = request.getParameter("num1"); 
        String n2 = request.getParameter("num2");

        // Check if values are not null (i.e., form has been submitted)
        if(n1 != null && n2 != null) {
            try {
                // Convert String parameters to Double for calculation
                double val1 = Double.parseDouble(n1);
                double val2 = Double.parseDouble(n2);
                
                // Calculate the sum
                double sum = val1 + val2;

                // JSP Expression tag (<%= ... % >) to display the result directly
                %>
                <h3>Result:</h3>
                <p>The sum of <%= val1 %> and <%= val2 %> is: <b><%= sum %></b></p>
                <%
            } catch (NumberFormatException e) {
                // Handle non-numeric input
                out.println("<p style='color:red'>Invalid input! Please enter numbers.</p>");
            }
        }
    %>
</body>
</html>

<%-- 
  OUTPUT:
  -------
  Case: User enters 10 and 20
  Browser displays:
  Result:
  The sum of 10.0 and 20.0 is: 30.0

  Explanation:
  - request.getParameter("name") is used to fetch form data in JSP.
  - Scriptlets <% %> are used for processing logic.
  - Expressions <%= %> are used for outputting values.
--%>
