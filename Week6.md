# Week 6 Notes

## JSP, JavaBeans, and MVC Architecture

---

# 1. JavaServer Pages (JSP)

## 1.1 What is JSP

**JavaServer Pages (JSP)** is a server-side technology used to create dynamic web pages using Java. It allows developers to embed Java code inside HTML.

JSP is part of the **Java EE (Jakarta EE)** platform and works with **Servlets** behind the scenes.

### Key Characteristics

- Runs on the **server side**
- Generates **dynamic HTML content**
- Compiled into **Servlets**
- Simplifies web development compared to writing Servlets manually
- Integrates with **JavaBeans and MVC architecture**

### Basic JSP Example

```
<html>
<body>

<h2>Hello World</h2>
<%
out.println("Welcome to JSP Programming");
%>

</body>
</html>
```

Here:

- HTML builds the page structure
- Java code executes on the server

# 2. JSP Lifecycle and JSP Engine

## 2.1 JSP Engine

The **JSP Engine** is a component of the **web container (like Apache Tomcat)** responsible for processing JSP files.

It converts JSP pages into **Servlets**, compiles them, and executes them.

### JSP Processing Flow

1. Client sends request for `.jsp`
2. Server sends request to **JSP engine**
3. JSP converted into **Servlet**
4. Servlet compiled into `.class`
5. Servlet executed
6. Response sent back to client

## 2.2 JSP Lifecycle

The lifecycle of JSP consists of **five stages**.

### 1. Translation Phase

JSP is translated into a **Servlet (.java file)**.

```
example.jsp → example_jsp.java
```

### 2. Compilation Phase

The servlet file is compiled into a **class file**.

```
example_jsp.java → example_jsp.class
```


### 3. Class Loading

The compiled servlet class is loaded by the **class loader**.

### 4. Instantiation

An object of the servlet is created.

### 5. Initialization and Execution

Methods executed:

| Method | Purpose |
| --- | --- |
| `jspInit()` | Initialization of JSP |
| `_jspService()` | Handles client requests |
| `jspDestroy()` | Cleanup before JSP removal |

Example lifecycle methods:
public void jspInit() {}

public void _jspService(HttpServletRequest request, HttpServletResponse response) {}

public void jspDestroy() {}

# 3. JSP Implicit Objects

JSP provides **built-in objects automatically available inside JSP pages**.

No need to create or import them.

### List of JSP Implicit Objects


## JSP, JavaBeans, and MVC Architecture

---

# 1. JavaServer Pages (JSP)

## 1.1 What is JSP

**JavaServer Pages (JSP)** is a server-side technology used to create dynamic web pages using Java. It allows developers to embed Java code inside HTML.

JSP is part of the **Java EE (Jakarta EE)** platform and works with **Servlets** behind the scenes.

### Key Characteristics

- Runs on the **server side**
- Generates **dynamic HTML content**
- Compiled into **Servlets**
- Simplifies web development compared to writing Servlets manually
- Integrates with **JavaBeans and MVC architecture**

### Basic JSP Example

```
<html>
<body>

<h2>Hello World</h2>
<%
out.println("Welcome to JSP Programming");
%>

</body>
</html>
```

Here:

- HTML builds the page structure
- Java code executes on the server

---

# 2. JSP Lifecycle and JSP Engine

## 2.1 JSP Engine

The **JSP Engine** is a component of the **web container (like Apache Tomcat)** responsible for processing JSP files.

It converts JSP pages into **Servlets**, compiles them, and executes them.

### JSP Processing Flow

1. Client sends request for `.jsp`
2. Server sends request to **JSP engine**
3. JSP converted into **Servlet**
4. Servlet compiled into `.class`
5. Servlet executed
6. Response sent back to client

---

## 2.2 JSP Lifecycle

The lifecycle of JSP consists of **five stages**.

### 1. Translation Phase

JSP is translated into a **Servlet (.java file)**.

```
example.jsp → example_jsp.java
```

### 2. Compilation Phase

The servlet file is compiled into a **class file**.

```
example_jsp.java → example_jsp.class
```

### 3. Class Loading

The compiled servlet class is loaded by the **class loader**.

### 4. Instantiation

An object of the servlet is created.

### 5. Initialization and Execution

Methods executed:

| Method | Purpose |
| --- | --- |
| `jspInit()` | Initialization of JSP |
| `_jspService()` | Handles client requests |
| `jspDestroy()` | Cleanup before JSP removal |

Example lifecycle methods:

```java
public void jspInit() {}

public void _jspService(HttpServletRequest request, HttpServletResponse response) {}

public void jspDestroy() {}
```

---

# 3. JSP Implicit Objects

JSP provides **built-in objects automatically available inside JSP pages**.

No need to create or import them.

### List of JSP Implicit Objects

| Object | Type | Purpose |
| --- | --- | --- |
| `request` | HttpServletRequest | Client request data |
| `response` | HttpServletResponse | Response to client |
| `out` | JspWriter | Sends output to browser |
| `session` | HttpSession | Maintains user session |
| `application` | ServletContext | Application-wide data |
| `config` | ServletConfig | Configuration information |
| `pageContext` | PageContext | Access page attributes |
| `page` | Object | Reference to JSP instance |
| `exception` | Throwable | Error handling |

### Example

```
<%
String name = request.getParameter("name");
out.println("Hello " + name);
%>
```

---

# 4. JSP Scripting Elements and Directives

JSP allows embedding Java code through **scripting elements** and **directives**.

---

## 4.1 Scripting Elements

### 1. Scriptlet

Used to insert Java code inside JSP.

Syntax:

```
<% Java Code %>
```

Example:

```
<%
int a = 10;
int b = 20;
out.println(a + b);
%>
```

---

### 2. Expression

Used to display values directly.

Syntax:

```
<%= expression %>
```

Example:

```
Current Time: <%= new java.util.Date() %>
```

---

### 3. Declaration

Used to declare variables or methods.

Syntax:

```
<%! declaration %>
```

Example:

```
<%!
int square(int n){
    return n*n;
}
%>
```

---

## 4.2 JSP Directives

Directives provide **global instructions to the JSP container**.

### Types of Directives

| Directive | Purpose |
| --- | --- |
| page | Defines page properties |
| include | Includes another file |
| taglib | Declares custom tag library |

---

### Page Directive

```
<%@ page language="java" contentType="text/html" %>
```

Example options:

| Attribute | Description |
| --- | --- |
| `import` | Import Java classes |
| `session` | Enable session |
| `errorPage` | Error handling page |

Example:

```
<%@ page import="java.util.*" %>
```

---

### Include Directive

Includes a file during **translation time**.

```
<%@ include file="header.jsp" %>
```

---

### Taglib Directive

Used for **custom tag libraries (JSTL)**.

```
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
```

---

# 5. JSP Action Tags and Tag Libraries

Action tags perform **runtime operations**.

Syntax:

```
<jsp:actionName />
```

---

## Common JSP Action Tags

| Tag | Purpose |
| --- | --- |
| `<jsp:useBean>` | Create or access JavaBean |
| `<jsp:setProperty>` | Set Bean property |
| `<jsp:getProperty>` | Get Bean property |
| `<jsp:include>` | Include file at runtime |
| `<jsp:forward>` | Forward request |

---

### Example: JavaBean Usage

```
<jsp:useBean id="student" class="StudentBean"/>

<jsp:setProperty name="student" property="name" value="John"/>

Name: <jsp:getProperty name="student" property="name"/>
```

---

## Tag Libraries (JSTL)

**JSTL (JavaServer Pages Standard Tag Library)** provides tags for common tasks.

Examples include:

| Tag Library | Purpose |
| --- | --- |
| Core | Loops and conditions |
| SQL | Database access |
| XML | XML processing |
| Formatting | Internationalization |

Example:

```
<c:forEach var="i" begin="1" end="5">
Number: ${i}
</c:forEach>
```

---

# 6. JavaBeans Fundamentals

## 6.1 What is a JavaBean

A **JavaBean** is a reusable Java class used to store data and business logic.

### JavaBean Rules

A valid JavaBean must follow:

1. Public class
2. Default constructor
3. Private variables
4. Getter and Setter methods
5. Serializable (recommended)

---

### Example JavaBean

```java
public class StudentBean {

    private String name;
    private int age;

    public StudentBean(){}

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }
}
```

---

### Using JavaBean in JSP

```
<jsp:useBean id="student" class="StudentBean"/>

<jsp:setProperty name="student" property="name" value="Alex"/>

Name: <jsp:getProperty name="student" property="name"/>
```

---

# 7. MVC Architecture Using Servlet and JSP

## 7.1 What is MVC

**MVC (Model View Controller)** is a design pattern used for separating application logic.

It divides application into three components.

| Component | Responsibility |
| --- | --- |
| Model | Data and business logic |
| View | User interface |
| Controller | Handles requests and controls flow |

---

## 7.2 MVC in Java Web Applications

### Model

- JavaBeans
- Business logic classes
- Database access layer

Example:

```
StudentBean.java
StudentDAO.java
```

---

### View

Implemented using **JSP pages**.

Responsible for displaying data.

Example:

```
profile.jsp
```

---

### Controller

Implemented using **Servlets**.

Handles:

- Request processing
- Business logic invocation
- Response forwarding

Example:

```
StudentController.java
```

---

### MVC Flow

```
User Request
     ↓
Servlet (Controller)
     ↓
Model (JavaBeans / Business Logic)
     ↓
JSP (View)
     ↓
Response to Client
```

---

### MVC Example Flow

1. User submits form
2. Request goes to **Servlet**
3. Servlet interacts with **JavaBean**
4. Data forwarded to **JSP**
5. JSP displays results

Example servlet forwarding:

```java
RequestDispatcher rd = request.getRequestDispatcher("profile.jsp");
rd.forward(request,response);
```

---

# 8. Limitations of Scriptlets in JSP

Scriptlets were commonly used in early JSP development but are now **discouraged**.

### Major Problems

| Issue | Explanation |
| --- | --- |
| Poor readability | Mixing Java and HTML |
| Hard to maintain | Large JSP becomes messy |
| Breaks MVC principles | Business logic appears in view |
| Difficult debugging | Hard to track errors |
| Not reusable | Code duplication |

---

### Example of Bad Practice

```
<%
Connection con = DriverManager.getConnection(...);
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM student");
%>
```

Database logic inside JSP is **not recommended**.

---

### Modern Approach

Use:

- **Servlets** for logic
- **JavaBeans** for data
- **JSTL / EL** for display

Example:

```
Servlet → fetch data
Bean → store data
JSP → display using EL
```

---

# Key Summary




Object	           Type	                         Purpose
request	      HttpServletRequest	        Client request data
response	  HttpServletResponse	        Response to client
out	          JspWriter	                    Sends output to browser
session	      HttpSession	                Maintains user session
application	  ServletContext	            Application-wide data
config	      ServletConfig	                Configuration information
pageContext	  PageContext	                Access page attributes
page	      Object	                    Reference to JSP instance
exception	  Throwable	                    Error handling

### Example

```
<%
String name = request.getParameter("name");
out.println("Hello " + name);
%>
```

---

# 4. JSP Scripting Elements and Directives

JSP allows embedding Java code through **scripting elements** and **directives**.

---

## 4.1 Scripting Elements

### 1. Scriptlet

Used to insert Java code inside JSP.

Syntax:
```
<% Java Code %>
```

Example:

```
<%
int a = 10;
int b = 20;
out.println(a + b);
%>
```

### 2. Expression

Used to display values directly.

Syntax:

```
<%= expression %>
```

Example:
Current Time: <%= new java.util.Date() %>

### 3. Declaration

Used to declare variables or methods.

Syntax:

```
<%! declaration %>
```

Example:
<%!
int square(int n){
    return n*n;
}
%>

## 4.2 JSP Directives

Directives provide **global instructions to the JSP container**.

### Types of Directives

Directive	        Purpose
  page	        Defines page properties
  include	    Includes another file
  taglib	    Declares custom tag library

### Page Directive

```
<%@ page language="java" contentType="text/html" %>
```

Example options:

Attribute	Description
import	    Import Java classes
session	    Enable session
errorPage	Error handling page
Example:

```
<%@ page import="java.util.*" %>
```

### Include Directive

Includes a file during **translation time**.

```
<%@ include file="header.jsp" %>
```

---

### Taglib Directive

Used for **custom tag libraries (JSTL)**.

```
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
```

---

# 5. JSP Action Tags and Tag Libraries

Action tags perform **runtime operations**.

Syntax:

```
<jsp:actionName />
```
Common JSP Action Tags

Tag	Purpose
<jsp:useBean>	Create or access JavaBean
<jsp:setProperty>	Set Bean property
<jsp:getProperty>	Get Bean property
<jsp:include>	Include file at runtime
<jsp:forward>	Forward request


### Example: JavaBean Usage

```
<jsp:useBean id="student" class="StudentBean"/>

<jsp:setProperty name="student" property="name" value="John"/>

Name: <jsp:getProperty name="student" property="name"/>
```

## Tag Libraries (JSTL)

**JSTL (JavaServer Pages Standard Tag Library)** provides tags for common tasks.

Examples include:

Tag Library	                    Purpose
Core	                   Loops and conditions
SQL	                       Database access
XML	                       XML processing
Formatting	               Internationalization

Example:

```
<c:forEach var="i" begin="1" end="5">
Number: ${i}
</c:forEach>
```
# 6. JavaBeans Fundamentals

## 6.1 What is a JavaBean

A **JavaBean** is a reusable Java class used to store data and business logic.

### JavaBean Rules

A valid JavaBean must follow:

1. Public class
2. Default constructor
3. Private variables
4. Getter and Setter methods
5. Serializable (recommended)

---

### Example JavaBean
public class StudentBean {

    private String name;
    private int age;

    public StudentBean(){}

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public void setAge(int age){
        this.age = age;
    }
}

### Using JavaBean in JSP

```
<jsp:useBean id="student" class="StudentBean"/>

<jsp:setProperty name="student" property="name" value="Alex"/>

Name: <jsp:getProperty name="student" property="name"/>
```

---

# 7. MVC Architecture Using Servlet and JSP

## 7.1 What is MVC

**MVC (Model View Controller)** is a design pattern used for separating application logic.

It divides application into three components.

Component	                           Responsibility
Model	                             Data and business logic
View	                             User interface
Controller	                         Handles requests and controls flow

## 7.2 MVC in Java Web Applications

### Model

- JavaBeans
- Business logic classes
- Database access layer

Example:

```
StudentBean.java
StudentDAO.java
```

### View

Implemented using **JSP pages**.

Responsible for displaying data.

Example:

```
profile.jsp
```

---

### Controller

Implemented using **Servlets**.

Handles:

- Request processing
- Business logic invocation
- Response forwarding

Example:
```
StudentController.java
```

### MVC Flow

```
User Request
     ↓
Servlet (Controller)
     ↓
Model (JavaBeans / Business Logic)
     ↓
JSP (View)
     ↓
Response to Client
```

### MVC Example Flow

1. User submits form
2. Request goes to **Servlet**
3. Servlet interacts with **JavaBean**
4. Data forwarded to **JSP**
5. JSP displays results

Example servlet forwarding:

```java
RequestDispatcher rd = request.getRequestDispatcher("profile.jsp");
rd.forward(request,response);
```
# 8. Limitations of Scriptlets in JSP

Scriptlets were commonly used in early JSP development but are now **discouraged**.

### Major Problems

Issue	                                                Explanation
Poor readability	                                  Mixing Java and HTML
Hard to maintain	                                  Large JSP becomes messy
Breaks MVC principles	                              Business logic appears in view
Difficult debugging	                                  Hard to track errors
Not reusable	                                      Code duplication


### Example of Bad Practice

```
<%
Connection con = DriverManager.getConnection(...);
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM student");
%>
```

Database logic inside JSP is **not recommended**.

---

### Modern Approach

Use:

- **Servlets** for logic
- **JavaBeans** for data
- **JSTL / EL** for display

Example:

Servlet → fetch data
Bean → store data
JSP → display using EL









