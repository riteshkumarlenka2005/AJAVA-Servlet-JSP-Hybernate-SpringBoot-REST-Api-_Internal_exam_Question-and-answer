/*
 * Q74. Write a Hibernate program to insert Employee record.
 * Q75. Write a Hibernate program to fetch all records using HQL.
 * Q77. Write a Hibernate program to delete a record by ID.
 * Q78. Write a Hibernate program to update an Employee’s salary using HQL 
 *      and a Session. Execute the update and commit transaction.
 */

// ==========================================
// FILE 1: EmployeeOperations.java
// ==========================================

import org.hibernate.Session;                         // Hibernate session for DB interaction
import org.hibernate.SessionFactory;                  // Factory for session objects
import org.hibernate.Transaction;                     // Interface for ACID transactions
import org.hibernate.cfg.Configuration;              // Reads hibernate.cfg.xml
import org.hibernate.query.Query;                     // For HQL (Hibernate Query Language)
import java.util.List;                                // For storing list of results

public class EmployeeOperations {

    // Helper method to get the session factory
    private static SessionFactory getSessionFactory() {
        return new Configuration().configure().buildSessionFactory();
    }

    // --- Q74: INSERT EMPLOYEE RECORD ---
    public static void insertEmployee(String name, double salary) {
        SessionFactory factory = getSessionFactory();
        Session session = factory.openSession();      // Opens a new session
        Transaction tx = session.beginTransaction();  // Starts a database transaction

        // Create a new Employee object
        Employee emp = new Employee();
        emp.setName(name);
        emp.setSalary(salary);

        // Save the object to the database
        session.save(emp);                             // Hibernate generates INSERT SQL

        tx.commit();                                   // Commits changes to the database
        System.out.println("Employee inserted successfully!");
        session.close();
    }

    // --- Q75: FETCH ALL RECORDS USING HQL ---
    public static void fetchAllEmployees() {
        SessionFactory factory = getSessionFactory();
        Session session = factory.openSession();

        // HQL (Hibernate Query Language) uses class names, not table names
        String hql = "FROM Employee";                 // 'Employee' is the Java class name
        Query<Employee> query = session.createQuery(hql, Employee.class);
        List<Employee> employees = query.list();       // Execute query and get list

        System.out.println("Employee List:");
        for (Employee emp : employees) {
            System.out.println("ID: " + emp.getId() + ", Name: " + emp.getName() + ", Salary: " + emp.getSalary());
        }

        session.close();
    }

    // --- Q77: DELETE A RECORD BY ID ---
    public static void deleteEmployee(int id) {
        SessionFactory factory = getSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // Load the persistent instance of Employee
        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            session.delete(emp);                       // Delete if record exists
            System.out.println("Employee with ID " + id + " deleted.");
        } else {
            System.out.println("Employee not found!");
        }

        tx.commit();
        session.close();
    }

    // --- Q78: UPDATE SALARY USING HQL ---
    public static void updateEmployeeSalary(int id, double newSalary) {
        SessionFactory factory = getSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // HQL UPDATE query to change salary for a specific ID
        String hql = "UPDATE Employee SET salary = :newSal WHERE id = :empId";
        Query<?> query = session.createQuery(hql);
        
        // Setting parameters in HQL (helps prevent SQL injection)
        query.setParameter("newSal", newSalary);
        query.setParameter("empId", id);

        int result = query.executeUpdate();             // Returns number of rows affected
        tx.commit();                                   // Explicitly commit update

        System.out.println("No. of records updated: " + result);
        session.close();
    }

    // MAIN METHOD TO TEST OPERATIONS
    public static void main(String[] args) {
        insertEmployee("Rajesh Kumar", 50000.0);       // Q74: Insert
        fetchAllEmployees();                           // Q75: Fetch All
        updateEmployeeSalary(1, 60000.0);               // Q78: Update Salary
        deleteEmployee(1);                              // Q77: Delete ID 1
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Console Output:
 * 1. Hibernate: insert into employee_table (emp_name, emp_salary) values (?, ?)
 *    Employee inserted successfully!
 * 2. Hibernate: select * from employee_table
 *    Employee List: ID: 1, Name: Rajesh Kumar, Salary: 50000.0
 * 3. Hibernate: update employee_table set emp_salary=? where emp_id=?
 *    No. of records updated: 1
 * 4. Hibernate: delete from employee_table where emp_id=?
 *    Employee with ID 1 deleted.
 */

// Explanation:
// - Session: Primary interface for persistence (CRUD).
// - SessionFactory: Heavyweight object, should be created once per application.
// - Transaction: Ensures that changes are permanent only if successful (ACID).
// - HQL (Hibernate Query Language): Database-independent query language.
