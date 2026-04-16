# Week 7 Notes

# **Hibernate ORM & Spring Core**

---

# **1. Object Relational Mapping (ORM) Principles**

### **Definition**

ORM is a technique that maps **Java objects ↔ relational database tables**.

Core Idea

OOP World	                DB World
Class	                     Table
Object	                      Row
Field	                     Column

### **Problem ORM Solves**

Without ORM:

- Manual SQL
- Boilerplate JDBC
- Tight DB coupling

With ORM:

- Write Java → ORM handles SQL

---

### **Key ORM Features**

- Automatic table mapping
- CRUD abstraction
- Transaction handling
- Caching
- Lazy loading

### **Example**

```
classStudent {
intid;
Stringname;
}
```

Mapped to:

```
STUDENT TABLE
id | name
```

### **Advantages**

- Reduces boilerplate
- DB-independent
- Faster development

### **Disadvantages**

- Learning curve
- Performance tuning required

---

# **2. Hibernate Architecture**

### **High-Level Flow**

```
Application → Hibernate → JDBC → Database
```

---

### **Core Components**

### 1. Configuration

- Reads `hibernate.cfg.xml`

```
<propertyname="hibernate.dialect">org.hibernate.dialect.MySQLDialect</property>
```

---

### 2. SessionFactory

- Heavyweight (created once)
- Thread-safe

```
SessionFactoryfactory=newConfiguration().configure().buildSessionFactory();
```

---

### 3. Session

- Lightweight
- Used for CRUD


```
Sessionsession=factory.openSession();
```

---

### 4. Transaction

```
Transactiontx=session.beginTransaction();
```

---

### 5. Query / Criteria API

Used to fetch data

---

### **Lifecycle Summary**

1. Load config
2. Create SessionFactory
3. Open Session
4. Begin Transaction
5. Perform operations
6. Commit & close

---

# **3. Entity Mapping using Annotations**

### **Basic Annotations**

importjakarta.persistence.*;


@Entity
@Table(name="students")
publicclassStudent {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
privateintid;

    @Column(name="student_name")
privateStringname;
}

### **Key Annotations**

Annotation	                 Purpose
@Entity	                 Marks class as DB entity
@Table	                 Maps to table
@Id	                     Primary key
@GeneratedValue	         Auto increment
@Column	                 Column mapping

Execution Example
Sessionsession=factory.openSession();
Transactiontx=session.beginTransaction();

Students=newStudent();
s.setName("Rehmat");

session.save(s);

tx.commit();
session.close();

# **4. Relationships and Cascading**

## **Types of Relationships**

---

### **1. One-to-One**

```
@OneToOne
@JoinColumn(name="profile_id")
privateProfileprofile;
```

---

### **2. One-to-Many**

```
@OneToMany(mappedBy="student",cascade=CascadeType.ALL)
privateList<Course>courses;
```

### **3. Many-to-One**

```
@ManyToOne
@JoinColumn(name="student_id")
privateStudentstudent;
```

---

### **4. Many-to-Many**

```
@ManyToMany
@JoinTable(
name="student_course",
joinColumns= @JoinColumn(name="student_id"),
inverseJoinColumns= @JoinColumn(name="course_id")
)
privateList<Course>courses;
```
## **Cascading**

### **Definition**

Automatically propagates operations.

### **Example**

```
@OneToMany(cascade=CascadeType.ALL)
```

### **Types**

- ALL
- PERSIST
- MERGE
- REMOVE
- REFRESH

### **Concept**

Save parent → children saved automatically.

---

# **5. Hibernate Query Language (HQL)**

### **Definition**

Object-oriented query language (NOT table-based).

---

### **Basic Syntax**

```
Stringhql="FROM Student";
List<Student>list=session.createQuery(hql).list();
```

### **With Condition**

```
Stringhql="FROM Student WHERE name = :name";
Queryq=session.createQuery(hql);
q.setParameter("name","Rehmat");
```

---

### **Select Specific Fields**

```
Stringhql="SELECT name FROM Student";
```

---

### **Update Query**

```
Stringhql="UPDATE Student SET name='John' WHERE id=1";
```

### **Delete Query**

```
Stringhql="DELETE FROM Student WHERE id=1";
```

---

### **Why HQL**

- Works on objects
- DB independent

---

# **6. Spring Framework Overview**

### **Definition**

A **lightweight framework** for building Java applications.

### **Core Philosophy**

- Loose coupling
- Modular architecture
- Dependency injection

---

### **Spring Modules**

- Core (IoC)
- AOP
- JDBC
- ORM
- MVC
- Boot

### **Why Spring?**

- Eliminates boilerplate
- Integrates with Hibernate
- Enterprise-ready

---

### **Simple Spring Example**

ApplicationContextcontext=
newClassPathXmlApplicationContext("beans.xml");

Students=context.getBean("student",Student.class);

# **7. Inversion of Control (IoC) & Dependency Injection (DI)**

---

## **Inversion of Control (IoC)**

### **Definition**

Object creation is controlled by the **container**, not the developer.

---

### **Without IoC**

```
Students=newStudent();
```

---

### **With IoC**

```
Students=context.getBean("student");
```
## **Dependency Injection (DI)**

### **Definition**

Dependencies are **injected externally**, not created internally.

---

### **Types of DI**

### 1. Constructor Injection

```
publicStudent(Coursecourse) {
this.course=course;
}
```
### 2. Setter Injection

```
publicvoidsetCourse(Coursecourse) {
this.course=course;
}
```
### 3. Field Injection (Not recommended)

```
@Autowired
privateCoursecourse;
```

## **Spring Annotation Example**

```
@Component
publicclassStudent {

    @Autowired
privateCoursecourse;
}
```

## **Benefits of IoC & DI**

- Loose coupling
- Easy testing
- Scalable architecture












