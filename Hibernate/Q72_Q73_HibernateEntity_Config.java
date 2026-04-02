/*
 * Q72. Create a Hibernate Entity class using annotations such as @Entity, @Id, and @Column. 
 *      Explain how ORM mapping works.
 *
 * Q73. Write a Hibernate configuration file (hibernate.cfg.xml).
 */

// ==========================================
// FILE 1: Employee.java (Hibernate Entity)
// ==========================================

import javax.persistence.*;                           // Import JPA/Hibernate annotations

@Entity                                                // Marks this class as a persistent entity
@Table(name = "employee_table")                        // Specifies the table name in database
public class Employee {

    @Id                                                // Marks this field as the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID is auto-incremented by the database
    @Column(name = "emp_id")                           // Maps field to "emp_id" column
    private int id;

    @Column(name = "emp_name", nullable = false)       // Maps field to "emp_name", cannot be null
    private String name;

    @Column(name = "emp_salary")                       // Maps field to "emp_salary" column
    private double salary;

    // Default constructor (required by Hibernate)
    public Employee() {}

    // Parameterized constructor
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getters and Setters (Standard accessors)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}

// ==========================================
// FILE 2: hibernate.cfg.xml (Configuration)
// ==========================================
/*
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE hibernate-configuration PUBLIC
        "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
        "http://www.hibernate.org/dtd/hibernate-configuration-3.0.dtd">

<hibernate-configuration>
    <session-factory>
        <!-- Database Connection Settings -->
        <property name="hibernate.connection.driver_class">com.mysql.cj.jdbc.Driver</property>
        <property name="hibernate.connection.url">jdbc:mysql://localhost:3306/testdb</property>
        <property name="hibernate.connection.username">root</property>
        <property name="hibernate.connection.password">password</property>

        <!-- Hibernate SQL Dialect for MySQL -->
        <property name="hibernate.dialect">org.hibernate.dialect.MySQL8Dialect</property>

        <!-- Show SQL queries in the console -->
        <property name="hibernate.show_sql">true</property>

        <!-- Automatically create/update database tables based on Entity classes -->
        <property name="hibernate.hbm2ddl.auto">update</property>

        <!-- Declare our Entity class -->
        <mapping class="Employee"/>
    </session-factory>
</hibernate-configuration>
*/

// ==========================================
// Q72 EXPLANATION: How ORM Mapping Works?
// ==========================================
/*
 * ORM (Object-Relational Mapping) is a technique used to map data 
 * from an object-oriented programming language (like Java) 
 * to a relational database (like MySQL).
 *
 * 1. Mapping Classes to Tables: The @Entity annotation tells Hibernate 
 *    that a Java class (Employee) represents a table in the database.
 * 2. Mapping Fields to Columns: The @Column annotation maps a Java 
 *    attribute (name) to a specific database column (emp_name).
 * 3. Primary Key Mapping: The @Id annotation specifies which field 
 *    uniquely identifies a record (Primary Key).
 * 4. Automatic SQL: Hibernate uses metadata from the Entity class and XML 
 *    configuration to automatically generate and execute SQL queries 
 *    (INSERT, UPDATE, DELETE, SELECT), so developers don't have to 
 *    write raw SQL.
 */

// ==========================================
// OUTPUT:
// ==========================================
/*
 * When Hibernate starts:
 * Hibernate: create table employee_table (emp_id integer not null auto_increment, emp_name varchar(255) not null, emp_salary double precision, primary key (emp_id))
 * (Table is automatically created in MySQL based on the Java class)
 */
