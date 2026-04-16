# Week 8 Notes

# **Spring Boot, Security & Modern Web Development**

---

# **1. Spring Boot Architecture & Auto-Configuration**

### **What Spring Boot Solves**

Classic Spring:

- XML configs
- Manual setup
- Dependency chaos

Spring Boot:

- Convention over configuration
- Embedded server
- Production-ready defaults

---

### **Core Architecture**
Application
   ↓
Spring Boot (Auto Config)
   ↓
Spring Framework (Core, MVC, AOP)
   ↓
Embedded Server (Tomcat)
   ↓
Database

### **Key Components**

### 1. Starter Dependencies

Predefined bundles

```
spring-boot-starter-web
spring-boot-starter-data-jpa
```

### 2. Auto-Configuration

Spring configures beans automatically based on:

- Classpath
- Properties
- Dependencies

```
@SpringBootApplication
publicclassApp {
publicstaticvoidmain(String[]args) {
SpringApplication.run(App.class,args);
    }
}
```
### 3. Embedded Server

- No external Tomcat needed
- Runs via `main()`

---

### 4. application.properties

```
spring.datasource.url=jdbc:mysql://localhost:3306/db
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

### **Why It Matters**

- Zero boilerplate
- Fast setup
- Industry standard

---

# **2. Spring MVC Layered Architecture**

### **Standard Layers**

```
Controller → Service → Repository → Database
```
Layer Responsibilities

Layer	                     Role
Controller	               Handles HTTP requests
Service	                   Business logic
Repository	               DB interaction
Entity	                   Data model

### **Example**

### Controller

```
@RestController
@RequestMapping("/students")
publicclassStudentController {

    @Autowired
privateStudentServiceservice;

    @GetMapping("/{id}")
publicStudentgetStudent(@PathVariableintid) {
returnservice.getStudent(id);
    }
}
```
### Service

```
@Service
publicclassStudentService {

    @Autowired
privateStudentRepositoryrepo;

publicStudentgetStudent(intid) {
returnrepo.findById(id).orElse(null);
    }
}
```

### Repository

```
publicinterfaceStudentRepositoryextendsJpaRepository<Student,Integer> {
}
```

# **3. Spring Data JPA**

### **Definition**

Abstraction over Hibernate → reduces DAO code.

---

### **Key Idea**

No need to write implementation.

---

### **Example**

```
publicinterfaceStudentRepositoryextendsJpaRepository<Student,Integer> {
}
```

### **Custom Query**

```
List<Student>findByName(String name);
```

---

### **Behind the Scenes**

Spring generates SQL from method names.

---

### **Annotations**

```
@Entity
@Id
@GeneratedValue
```

### **Advantages**

- Minimal code
- Built-in CRUD
- Pagination & sorting

---

# **4. Lombok Annotations**

### **Problem**

Too much boilerplate:

- Getters
- Setters
- Constructors

---

### **Solution: Lombok**

### **Example**

```
importlombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
publicclassStudent {
privateintid;
privateStringname;
}
```
Common Annotations

Annotation	                   Purpose
@Data	                      Getter + Setter + toString
@Getter / @Setter	          Individual
@NoArgsConstructor	          Default constructor
@AllArgsConstructor	          Full constructor
@Builder	                  Builder pattern

### **Impact**

Cleaner, readable code

---

# **5. Aspect Oriented Programming (AOP)**

### **Definition**

Separates cross-cutting concerns.
### **Examples**

- Logging
- Security
- Transactions

Core Concepts

Term	               Meaning
Aspect	              Logic (logging, etc.)
Join Point	          Method execution
Advice	              Action taken
Pointcut	          Where to apply

### **Example**

```
@Aspect
@Component
publicclassLoggingAspect {

    @Before("execution(* com.app.service.*.*(..))")
publicvoidlogBefore() {
System.out.println("Method called");
    }
}
```
### **Why AOP**

- Cleaner business logic
- No duplication

---

# **6. Spring Security Fundamentals**

### **Purpose**

Handles:

- Authentication (who you are)
- Authorization (what you can access)

### **Default Behavior**

- Auto login page
- Basic authentication

---

### **Basic Configuration**

@Configuration
@EnableWebSecurity
publicclassSecurityConfig {

    @Bean
publicSecurityFilterChainfilterChain(HttpSecurityhttp)throwsException {
http
.authorizeHttpRequests(auth ->auth
.requestMatchers("/public/**").permitAll()
.anyRequest().authenticated()
            )
.formLogin();

returnhttp.build();
    }
}

### **Concepts**

Term	                     Meaning
Authentication	             Login
Authorization	             Access control
Filter Chain	             Request processing

# **7. OAuth Authorization Concepts**

### **Definition**

A protocol for secure access without sharing passwords.

---

### **Example**

“Login with Google”
Actors

Role	                   Description
Resource Owner	           User
Client	                   App
Authorization Server	   Google
Resource Server	           API

### **Flow (Simplified)**

1. User clicks login
2. Redirect to provider
3. User authenticates
4. Token returned
5. App uses token

---

### **Key Term**

- **Access Token** → temporary key

# **8. Introduction to RESTful Web Services**

### **Definition**

APIs following REST principles using HTTP.

---

### **HTTP Methods**

Method	               Operation
GET	                   Fetch
POST	               Create
PUT	                   Update
DELETE	               Remove


### **REST Example**

```
@RestController
@RequestMapping("/students")
publicclassStudentController {

    @PostMapping
publicStudentadd(@RequestBodyStudents) {
returnservice.save(s);
    }

    @GetMapping("/{id}")
publicStudentget(@PathVariableintid) {
returnservice.get(id);
    }
}
```

### **Key Principles**

- Stateless
- Resource-based URLs
- JSON communication

---

### **Sample JSON**

```
{
  "id":1,
  "name":"Rehmat"
}
```









