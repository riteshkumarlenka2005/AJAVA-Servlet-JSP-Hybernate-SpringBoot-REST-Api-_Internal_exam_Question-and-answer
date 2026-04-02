/*
 * Q76. Write a Hibernate program to save a Student (id, name, age, course) 
 *      into the database. Configure Hibernate, create a Session, 
 *      save the object, and commit the transaction.
 */

// ==========================================
// FILE 1: Student.java (Entity Class)
// ==========================================

import javax.persistence.*;

@Entity                                                // Maps class to database table
@Table(name = "student_records")
public class Student {

    @Id                                                // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "std_name")
    private String name;

    @Column(name = "std_age")
    private int age;

    @Column(name = "std_course")
    private String course;

    // Constructors
    public Student() {}
    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}

// ==========================================
// FILE 2: SaveStudent.java (Main Program)
// ==========================================

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveStudent {
    public static void main(String[] args) {

        // 1. Configure Hibernate by reading hibernate.cfg.xml
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");            // Default file path

        // 2. Create SessionFactory (Weighty object, created once)
        SessionFactory factory = cfg.buildSessionFactory();

        // 3. Create a Session (Lightweight object, created per work unit)
        Session session = factory.openSession();

        // 4. Start a Transaction (Must for all DB modification operations)
        Transaction tx = session.beginTransaction();

        try {
            // 5. Create Student object (Transient state)
            Student s = new Student("Aryan", 20, "Computer Science");

            // 6. Save the object (Persistent state)
            session.save(s);                            // Generates INSERT SQL

            // 7. Commit the transaction (Persist changes to DB)
            tx.commit();
            System.out.println("Student record saved successfully!");

        } catch (Exception e) {
            // Rollback if something goes wrong
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            // 8. Close session and factory resources
            session.close();
            factory.close();
        }
    }
}

// ==========================================
// OUTPUT:
// ==========================================
/*
 * Console Output:
 * Hibernate: insert into student_records (std_name, std_age, std_course) values (?, ?, ?)
 * Student record saved successfully!
 *
 * Explanation:
 * - Configuration Class: Used to set properties and load XML files.
 * - SessionFactory: Factory to produce Session objects; interacts with DB.
 * - Session: Opens a database connection for CRUD operations.
 * - Transaction: Required to persist entity modifications to the database.
 */
