<%-- 
  Q67. Write a JSP page to display multiplication table.
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>JSP Multiplication Table</title>              <!-- Browser tab title -->
</head>
<body>
    <h2>Multiplication Table Generator</h2>

    <!-- HTML form to accept the number for table generation -->
    <form action="Q67_MultiplicationTable.jsp" method="get">
        Enter a Number: <input type="number" name="number" required /><br/><br/>
        <input type="submit" value="Generate Table" />
    </form>

    <hr/>

    <% 
        // JSP Scriptlet tag for Java processing logic
        
        // Retrieve the input parameter "number" from the request
        String numStr = request.getParameter("number");

        // If form has been submitted and number is provided
        if(numStr != null && !numStr.isEmpty()) {
            
            // Convert String to integer
            int n = Integer.parseInt(numStr);
            %>
            <h3>Multiplication Table for <%= n %>:</h3>
            <table border="1" cellpadding="5">
                <% 
                    // Use a for loop to iterate from 1 to 10
                    for (int i = 1; i <= 10; i++) {
                        // Calculate the product
                        int result = n * i;
                        
                        // Output each row of the multiplication table
                        // <%= ... % > expression tag outputs the value directly
                %>
                <tr>
                    <td><%= n %> x <%= i %></td>
                    <td>=</td>
                    <td><b><%= result %></b></td>
                </tr>
                <% 
                    } // Closing the for loop
                %>
            </table>
            <%
        }
    %>
</body>
</html>

<%-- 
  OUTPUT:
  -------
  Case: User enters 5
  Browser displays:
  Multiplication Table for 5:
  5 x 1 = 5
  5 x 2 = 10
  ...
  5 x 10 = 50

  Explanation:
  - <table border="1"> is used to format the result.
  - A for-loop inside <% %> scriptlets iterates 10 times.
  - <%= %> expression tags are used to output values within table cells.
--%>
