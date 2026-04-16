# Week 2 Notes

## **1. Enterprise Java Applications**

### Definition

An **Enterprise Java Application** is a large-scale, distributed software system designed to support:

- Multiple concurrent users
- Persistent data storage
- High reliability, scalability, and security

### Characteristics

- Uses databases for permanent storage
- Supports concurrent access
- Follows layered architecture
- Emphasizes maintainability and performance

### Examples

- Banking systems
- E-commerce platforms
- University management systems

### Difference Between Core Java and Enterprise Java

| Core Java | Enterprise Java |
| --- | --- |
| Single-user programs | Multi-user systems |
| File-based or memory-based | Database-driven |
| Limited scalability | Highly scalable |
| Local execution | Server-based |

---

## **2. Need for Databases in Java Applications**

### Problems with File-Based Storage

- Data redundancy
- Lack of concurrency control
- Security issues
- Difficult searching and updating
- No data integrity enforcement

### Advantages of Databases

- Structured data storage
- Fast retrieval using SQL
- Concurrent access support
- Data integrity through constraints
- Transaction management

---

## **3. JDBC (Java Database Connectivity)**

### Definition

**JDBC** is a standard Java API that enables Java applications to connect to databases, execute SQL statements, and process results.

### Purpose of JDBC

- Acts as a bridge between Java and databases
- Provides database independence
- Allows execution of SQL from Java programs

### Advantages of JDBC

- Platform independent
- Vendor independent
- Secure database access
- Standardized API

---

## **4. JDBC Architecture**

### JDBC Layered Architecture

JDBC follows a layered design consisting of:

1. Java Application
2. JDBC API
3. JDBC Driver
4. Database

### Working Principle

- Java application calls JDBC API methods
- JDBC driver translates calls into database-specific protocol
- Database executes SQL and returns results

### Important Point (Exam Tip)

> Java applications never communicate directly with databases — JDBC drivers always act as intermediaries.
> 

---

## **5. Two-Tier and Three-Tier Architecture**

### Two-Tier Architecture

**Definition:**

Direct communication between Java application and database.

**Structure:**

```
JavaApplication →Database

```

**Advantages:**

- Simple design
- Faster execution
- Easy to develop

**Disadvantages:**

- Poor scalability
- Security risks
- Tight coupling

---

### Three-Tier Architecture

**Definition:**

Client communicates with database through an application server.

**Structure:**

```
Client → ApplicationServer → Database

```

**Advantages:**

- High scalability
- Improved security
- Centralized business logic
- Better maintainability

**Usage:**

- Enterprise applications
- Web-based systems

---

## **6. JDBC Workflow (Steps of JDBC Execution)**

1. **Load JDBC Driver**
    - Registers driver with DriverManager
2. **Establish Connection**
    - Creates session between Java and database
3. **Create Statement**
    - Sends SQL to database
4. **Execute SQL**
    - Executes DDL, DML, or DQL commands
5. **Process ResultSet**
    - Retrieves query results
6. **Close Resources**
    - Frees memory and database connections

### Importance

Proper workflow ensures:

- Efficient execution
- Resource safety
- Stable applications

---

## **7. JDBC Core Components**

### DriverManager

- Manages JDBC drivers
- Establishes database connections

### Connection

- Represents a session with the database
- Required for all database operations

### Statement

- Executes static SQL queries
- Vulnerable to SQL injection

### PreparedStatement

- Executes parameterized SQL queries
- Precompiled and secure

### ResultSet

- Stores data returned from SELECT queries
- Cursor-based navigation

### SQLException

- Handles database access errors
- Provides error code and SQL state

---

## **8. JDBC Driver Types**

### Type 1 – JDBC-ODBC Bridge Driver

- Uses ODBC to connect database
- Platform dependent
- Deprecated and obsolete

---

### Type 2 – Native API Driver

- Uses native database libraries
- Platform dependent
- Rarely used

---

### Type 3 – Network Protocol Driver

- Uses middleware server
- Database independent
- Slower due to extra layer

---

### Type 4 – Thin Driver

- Pure Java driver
- Platform independent
- Direct communication with database
- Most widely used in industry

**Exam Highlight:**

> Type 4 driver is preferred due to performance and portability.
> 

---

## **9. SQL Fundamentals**

### SQL Definition

**Structured Query Language (SQL)** is used to define, manipulate, and retrieve data from relational databases.

---

### SQL Command Categories

### DDL (Data Definition Language)

- CREATE
- ALTER
- DROP
- TRUNCATE

Used to define database structure.

---

### DML (Data Manipulation Language)

- INSERT
- UPDATE
- DELETE

Used to modify data.

---

### DQL (Data Query Language)

- SELECT

Used to retrieve data.

---

## **10. Database Constraints**

### Purpose

Constraints enforce data integrity and consistency.

### Types of Constraints

- PRIMARY KEY – uniquely identifies records
- FOREIGN KEY – enforces referential integrity
- UNIQUE – prevents duplicate values
- NOT NULL – disallows NULL values
- CHECK – enforces condition
- DEFAULT – assigns default value

---

## **11. CRUD Operations**

### CRUD Definition

CRUD represents basic database operations:

- Create
- Read
- Update
- Delete

### Importance

- Core of all database-driven applications
- Implemented using SQL commands via JDBC

---

## **12. Statement vs PreparedStatement**

| Feature | Statement | PreparedStatement |
| --- | --- | --- |
| SQL Injection | Vulnerable | Safe |
| Performance | Slower | Faster |
| Reusability | No | Yes |
| Maintainability | Poor | Good |
| Industry Usage | Low | High |

---

## **13. SQL Injection**

### Definition

SQL Injection is a security vulnerability where malicious SQL code is injected through user input.

### Impact

- Unauthorized data access
- Data manipulation
- Data loss

### Prevention Techniques

- Use PreparedStatement
- Validate user input
- Avoid dynamic SQL concatenation
- Use least-privilege database accounts

---

## **14. Exception Handling in JDBC**

### SQLException

- Checked exception
- Indicates database access errors
- Provides detailed error information

### Importance

- Prevents application crashes
- Improves debugging
- Ensures graceful failure

---

## **15. Resource Management in JDBC**

### Resources to Close

- ResultSet
- Statement / PreparedStatement
- Connection

### Importance

- Prevents memory leaks
- Avoids database connection exhaustion
- Improves performance and stability