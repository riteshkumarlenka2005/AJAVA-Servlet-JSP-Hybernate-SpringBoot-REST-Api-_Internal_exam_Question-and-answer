# Week 3 Notes

## 1. ResultSet

### Definition

A `ResultSet` is an object that represents the data returned from a database query executed using JDBC.

It acts as a cursor that points to rows in the database result.

Initially, the cursor is positioned **before the first row**.

---

### Why ResultSet Exists

Java applications cannot directly read database tables.

JDBC returns data in the form of ResultSet so Java programs can:

- Iterate over records
- Retrieve column values
- Navigate rows
- Update records (optional)

---

### Important Characteristics

- Cursor-based navigation
- Column index starts from 1
- Supports forward or bidirectional movement depending on type
- Can be read-only or updatable

---

### Basic Example

```java
Statementst= con.createStatement();
ResultSetrs= st.executeQuery("SELECT * FROM student");

while(rs.next()) {
    System.out.println(rs.getInt(1) +" " + rs.getString(2));
}

```

---

### Explanation

- `executeQuery()` executes SELECT statement
- `next()` moves cursor to next row
- `getInt()` and `getString()` fetch column values

---

## 2. ResultSet Types

### Theory

By default, ResultSet can move only forward.

Advanced applications require backward navigation or random access.

JDBC provides three ResultSet types:

| Type | Description |
| --- | --- |
| TYPE_FORWARD_ONLY | Cursor moves only forward |
| TYPE_SCROLL_INSENSITIVE | Cursor moves both ways but ignores DB changes |
| TYPE_SCROLL_SENSITIVE | Cursor moves both ways and reflects DB changes |

---

### Creating Scrollable ResultSet

```java
Statementst= con.createStatement(
    ResultSet.TYPE_SCROLL_INSENSITIVE,
    ResultSet.CONCUR_READ_ONLY
);

```

---

### Navigation Example

```java
ResultSetrs= st.executeQuery("SELECT * FROM student");

rs.first();
rs.last();
rs.absolute(2);
rs.previous();

```

---

### Teaching Point

Scrollable ResultSet allows:

- Jumping to any row
- Browsing records
- Creating record viewers

---

## 3. ResultSet Concurrency Modes

### Definition

Concurrency mode specifies whether ResultSet can modify database data.

---

### Modes

| Mode | Description |
| --- | --- |
| CONCUR_READ_ONLY | Cannot modify data |
| CONCUR_UPDATABLE | Can update, insert, delete |

---

### Updatable ResultSet Example

```java
Statementst= con.createStatement(
    ResultSet.TYPE_SCROLL_INSENSITIVE,
    ResultSet.CONCUR_UPDATABLE
);

ResultSetrs= st.executeQuery("SELECT * FROM student");

rs.next();
rs.updateString("name","Rahul");
rs.updateRow();

```

---

### Insert Using ResultSet

```java
rs.moveToInsertRow();
rs.updateInt("id",105);
rs.updateString("name","Ananya");
rs.insertRow();

```

---

## 4. ResultSetMetaData

### Definition

ResultSetMetaData provides information about columns of ResultSet.

It describes structure, not data.

---

### Used When

- Table schema is unknown
- Dynamic reporting
- Generic database tools

---

### Common Methods

- getColumnCount()
- getColumnName()
- getColumnTypeName()
- isNullable()

---

### Example

```java
ResultSetMetaDatamd= rs.getMetaData();
intcols= md.getColumnCount();

for(int i=1;i<=cols;i++) {
    System.out.println(md.getColumnName(i)+" "+md.getColumnTypeName(i));
}

```

---

## 5. Batch Processing

### Definition

Batch processing allows grouping multiple SQL statements and executing them together.

---

### Why Batch Processing

Normal execution:

Insert → DB

Insert → DB

Insert → DB

Batch execution:

Send all at once → DB

---

### Benefits

- Faster performance
- Reduced network overhead
- Suitable for bulk inserts

---

### Batch Example

```java
PreparedStatementps=
con.prepareStatement("INSERT INTO student VALUES(?,?,?)");

for(int i=0;i<3;i++) {
    ps.setInt(1,sc.nextInt());
    ps.setString(2,sc.next());
    ps.setInt(3,sc.nextInt());
    ps.addBatch();
}

ps.executeBatch();

```

---

## 6. JDBC Transaction Management

### Definition

A transaction is a group of SQL operations treated as a single logical unit.

Either all operations succeed or all fail.

---

### ACID Properties

- Atomicity – All or nothing
- Consistency – Valid state
- Isolation – Independent execution
- Durability – Permanent changes

---

### Transaction Example

```java
con.setAutoCommit(false);

try {
    stmt.executeUpdate("UPDATE acc SET bal=bal-1000 WHERE id=1");
    stmt.executeUpdate("UPDATE acc SET bal=bal+1000 WHERE id=2");

    con.commit();
}
catch(Exception e) {
    con.rollback();
}

```

---

## 7. Stored Procedures

### Definition

A stored procedure is a SQL program stored inside the database.

---

### Advantages

- Faster execution
- Centralized logic
- Improved security
- Reusable

---

### Parameter Types

| Type | Direction |
| --- | --- |
| IN | Java to DB |
| OUT | DB to Java |
| INOUT | Both |

---

### Example

```sql
CREATEPROCEDURE getStudent(IN sid INT)
BEGIN
SELECT*FROM studentWHERE id=sid;
END;

```

---

## 8. CallableStatement

### Definition

CallableStatement is used to execute stored procedures from Java.

---

### IN Parameter Example

```java
CallableStatementcs=
con.prepareCall("{call getStudent(?)}");

cs.setInt(1,101);
ResultSetrs= cs.executeQuery();

```

---

### OUT Parameter Example

```java
CallableStatementcs=
con.prepareCall("{call totalStudents(?)}");

cs.registerOutParameter(1,Types.INTEGER);
cs.execute();

System.out.println(cs.getInt(1));

```

---

## 9. DAO Pattern

### Definition

DAO (Data Access Object) separates database logic from business logic.

---

### Purpose

- Clean architecture
- Reusable code
- Easier maintenance

---

### Structure

Model → DAO Interface → DAO Implementation → Main Program

---

### Example

Interface:

```java
publicinterfaceStudentDAO {
voidinsert(Student s);
}

```

Implementation:

```java
publicclassStudentDAOImplimplementsStudentDAO {
publicvoidinsert(Student s){
// JDBC code
   }
}

```

Main:

```java
StudentDAOdao=newStudentDAOImpl();
dao.insert(student);

```

---

## 10. Connection Pooling (Concept)

### Definition

Connection pooling reuses database connections instead of creating new ones repeatedly.

---

### Benefits

- Faster response
- Reduced DB load
- Enterprise standard

---

## 11. JDBC vs ORM

| JDBC | ORM |
| --- | --- |
| Manual SQL | Automatic mapping |
| More control | Faster development |
| Boilerplate | Cleaner code |

---

## Interview Key Points

- ResultSet holds query data
- Batch improves performance
- Transactions ensure consistency
- CallableStatement executes stored procedures
- DAO improves maintainability