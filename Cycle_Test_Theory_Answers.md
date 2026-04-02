# Cycle Test - Theory Questions and Answers

## PART A – 1 MARK QUESTIONS

1.  **A servlet is executed inside a ______ container.**
    *   **Answer:** Web (or Servlet)

2.  **What is Client–Server Architecture?**
    *   **Answer:** It is a distributed application structure that partitions tasks or workloads between the providers of a resource or service (servers) and service requesters (clients).

3.  **What is HTTP?**
    *   **Answer:** Hypertext Transfer Protocol (HTTP) is an application-layer protocol for transmitting hypermedia documents, such as HTML, between a web browser and a web server.

4.  **The method used to handle GET request is ______.**
    *   **Answer:** `doGet()`

5.  **The implicit object used to manage session in JSP is ______.**
    *   **Answer:** `session`

6.  **What is a Servlet?**
    *   **Answer:** A Servlet is a Java class used to extend the capabilities of servers that host applications accessed by means of a request-response programming model (primarily HTTP).

7.  **The process of converting Java objects to database tables is called ______.**
    *   **Answer:** ORM (Object-Relational Mapping).

8.  **What is JSP?**
    *   **Answer:** JavaServer Pages (JSP) is a technology used to create dynamic web content by embedding Java code into HTML pages using special tags.

9.  **The annotation used to define a bean in Spring is ______.**
    *   **Answer:** `@Bean` (or `@Component`, `@Service`, `@Repository`).

10. **What is Spring Boot?**
    *   **Answer:** Spring Boot is an extension of the Spring framework that simplifies the setup and development of new Spring applications through "opinionated" defaults and auto-configuration.

11. **The file used for Spring Boot configuration is ______.**
    *   **Answer:** `application.properties` (or `application.yml`).

12. **What is a Cookie?**
    *   **Answer:** A cookie is a small piece of data stored on the client's browser by the server to track user sessions, preferences, or other stateful information.

13. **The object used to read request parameters is ______.**
    *   **Answer:** `HttpServletRequest`.

14. **What is MVC Architecture?**
    *   **Answer:** Model-View-Controller (MVC) is a design pattern that separates an application into three main components: Model (Data/Logic), View (UI), and Controller (Flow Control).

15. **What is HttpSession?**
    *   **Answer:** `HttpSession` is an interface used to track a user's session across multiple requests in a web application.

16. **What is ORM?**
    *   **Answer:** Object-Relational Mapping (ORM) is a technique for mapping an object-oriented domain model to a relational database.

17. **The method used to destroy a servlet is ______.**
    *   **Answer:** `destroy()`.

18. **The annotation used for REST APIs is ______.**
    *   **Answer:** `@RestController`.

19. **What is REST API?**
    *   **Answer:** Representational State Transfer (REST) is an architectural style for providing interoperability between computer systems on the internet, typically using HTTP methods.

20. **The interface used for Hibernate session is ______.**
    *   **Answer:** `Session`.

---

## PART B – MCQ QUESTIONS

21. **Which is used to maintain user state?**
    *   (i) Servlet
    *   **(ii) Cookie**
    *   (iii) HTML
    *   (iv) CSS

22. **In client–server architecture, who sends the request?**
    *   (i) Server
    *   **(ii) Client**
    *   (iii) Database
    *   (iv) Network

23. **Which method sends data in URL?**
    *   (i) POST
    *   **(ii) GET**
    *   (iii) PUT
    *   (iv) DELETE

24. **Dynamic content is generated:**
    *   (i) Before execution
    *   **(ii) At runtime**
    *   (iii) Only once
    *   (iv) On client PC only

25. **Which is a server-side technology?**
    *   (i) HTML
    *   (ii) CSS
    *   **(iii) JSP**
    *   (iv) Bootstrap

26. **Which method is more secure for sending sensitive data?**
    *   (i) doGet
    *   **(ii) doPost**
    *   (iii) Both same
    *   (iv) None

27. **What does ORM stand for?**
    *   (i) Object Relation Method
    *   **(ii) Object Relational Mapping**
    *   (iii) Object Resource Model
    *   (iv) Object Relational Module

28. **Which annotation marks a class as Entity?**
    *   (i) @Table
    *   **(ii) @Entity**
    *   (iii) @Column
    *   (iv) @Id

29. **Which annotation defines the primary key in Hibernate?**
    *   (i) @Column
    *   (ii) @Primary
    *   (iii) @Key
    *   **(iv) @Id**

30. **Which is used to map HTTP requests?**
    *   **(i) @RequestMapping**
    *   (ii) @Autowired
    *   (iii) @Bean
    *   (iv) @Component

31. **Which program runs inside a server container?**
    *   (i) HTML
    *   (ii) CSS
    *   **(iii) Servlet**
    *   (iv) JavaScript

32. **Which scope exists till browser closes?**
    *   (i) Request
    *   **(ii) Session**
    *   (iii) Page
    *   (iv) Application

33. **doGet() method handles which HTTP request?**
    *   (i) POST
    *   (ii) PUT
    *   **(iii) GET**
    *   (iv) DELETE

34. **Which is NOT a HTTP method?**
    *   (i) GET
    *   (ii) POST
    *   **(iii) FETCH**
    *   (iv) DELETE

35. **Which of the following is used for session tracking?**
    *   (i) Cookies
    *   (ii) HttpSession
    *   (iii) URL rewriting
    *   **(iv) All of the above**

36. **Which file is used for dependency management?**
    *   (i) web.xml
    *   **(ii) pom.xml**
    *   (iii) config.xml
    *   (iv) app.xml

37. **Which configuration file is used in Hibernate?**
    *   (i) web.xml
    *   (ii) pom.xml
    *   **(iii) hibernate.cfg.xml**
    *   (iv) config.xml

38. **Which is used to define primary key in JPA?**
    *   (i) @Column
    *   **(ii) @Id**
    *   (iii) @Key
    *   (iv) @Primary

39. **Which method is used to save an object in Hibernate?**
    *   (i) insert()
    *   (ii) store()
    *   **(iii) save()**
    *   (iv) add()

40. **Which layer handles database operations?**
    *   (i) Controller
    *   (ii) Service
    *   **(iii) Repository**
    *   (iv) View

---

## PART C – 2 MARK QUESTIONS

41. **Explain lifecycle of a Servlet.**
    *   The servlet lifecycle consists of four steps:
        1.  **Loading and Instantiation:** The container finds and loads the servlet class.
        2.  **Initialization (`init` method):** The container calls the `init()` method once to initialize the servlet.
        3.  **Request Handling (`service` method):** The container calls the `service()` method for every request, which dispatches it to `doGet()`, `doPost()`, etc.
        4.  **Destruction (`destroy` method):** The container calls `destroy()` before removing the servlet instance.

42. **Differentiate between GET and POST.**
    *   **GET:** Parameters are appended to the URL; limited data size; less secure (visible in browser history); used for fetching data.
    *   **POST:** Parameters are sent in the request body; no data size limit; more secure; used for submitting/creating data.

43. **What is RequestDispatcher?**
    *   `RequestDispatcher` is an interface used to forward a request to another resource (servlet, JSP, or HTML) or include the content of another resource in the response.

44. **What is difference between forward() and sendRedirect()?**
    *   **forward():** Performed on the server-side; URL in the browser does not change; request/response objects are shared.
    *   **sendRedirect():** Performed on the client-side (302 response); URL in the browser changes; new request is created.

45. **Explain JSP lifecycle.**
    *   The JSP lifecycle includes:
        1.  **Translation:** JSP is translated into a Servlet (.java).
        2.  **Compilation:** Servlet is compiled into a class (.class).
        3.  **Loading/Instantiation:** The servlet class is loaded.
        4.  **Initialization (`jspInit`):** Initializing the JSP.
        5.  **Service (`_jspService`):** Handling client requests.
        6.  **Destruction (`jspDestroy`):** Clean up.

46. **What is an Entity class in Hibernate? Mention two annotations used.**
    *   An Entity class is a Java POJO that is mapped to a database table.
    *   **Annotations:** `@Entity` (marks the class) and `@Table` (specifies table name) or `@Id` (primary key).

47. **What is the role of @SpringBootApplication annotation?**
    *   It is a convenience annotation that combines three annotations: `@Configuration` (marks class as source of bean definitions), `@EnableAutoConfiguration` (automatically configures Spring), and `@ComponentScan` (scans for components in the package).

48. **What is Servlet Container?**
    *   A Servlet Container (e.g., Apache Tomcat) is a component of a web server that interacts with Java servlets, managing their lifecycle, mapping URLs to servlets, and ensuring proper security and multi-threading.

49. **What is dynamic content generation?**
    *   It refers to the process where a web server generates a response (e.g., HTML) at runtime based on user input, database queries, or server-side logic, rather than serving a pre-existing static file.

50. **What are JSP implicit objects?**
    *   These are objects automatically available in JSP pages without explicit declaration. Examples: `request`, `response`, `out`, `session`, `application`, `config`, `pageContext`, `page`, and `exception`.

51. **What is Bean in JavaBeans?**
    *   A Bean is a Java class that follows specific conventions: it must have a no-argument constructor, private fields with public getter/setter methods, and it should be serializable.

52. **Explain MVC with real-world example.**
    *   **Example: Ordering food at a Restaurant.**
        *   **Model:** The Kitchen (handles logic and data, prepares food).
        *   **View:** The Menu/Plate (what the customer sees/receives).
        *   **Controller:** The Waiter (takes orders from customer and delivers them to the kitchen).

53. **What are advantages of Hibernate?**
    *   Simplifies database code (no manual JDBC/SQL for CRUD).
    *   Database independence (HQL).
    *   Caching mechanism for better performance.
    *   Automatic table creation based on objects.

54. **Explain doGet() vs doPost().**
    *   `doGet()` handles GET requests (idempotent, data in URL).
    *   `doPost()` handles POST requests (non-idempotent, data in request body, preferred for sensitive data).

55. **What is a REST Controller in Spring Boot?**
    *   `@RestController` is a specialized controller used in RESTful web services. It combines `@Controller` and `@ResponseBody`, meaning it automatically serializes return objects into JSON/XML for the response body.

56. **What is a SessionFactory in Hibernate? Why is it important?**
    *   `SessionFactory` is a thread-safe object that holds the configuration for Hibernate and is used to create `Session` objects. It is important because it is an expensive object to create and acts as a factory for database connections.

57. **What is Dependency Injection (DI) in Spring?**
    *   DI is a design pattern where the container (Spring IoC) provides the dependencies (objects) a class needs, rather than the class creating them itself. This promotes loose coupling.

58. **What is Spring Data JPA? How does it simplify database operations?**
    *   Spring Data JPA is a part of the Spring Data project that adds a layer on top of JPA. It simplifies operations by allowing developers to define repository interfaces with method names (like `findByLastName`) which are automatically implemented by Spring at runtime.
