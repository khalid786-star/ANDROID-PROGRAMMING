# SQLite Database - CRUD Operations

## Objective

To perform Create, Read, Update and Delete operations using SQLite Database in Android.

## Files

| File | Description |
|---|---|
| MainActivity.java | Java implementation of SQLite CRUD |
| activity_main.xml | User interface |
| README.md | Practical documentation |

## Operations

| Operation | Description |
|---|---|
| Create | Creates the database and student table |
| Insert | Inserts a student record |
| Read | Displays all student records |
| Update | Updates a record using student ID |
| Delete | Deletes a record using student ID |

## Database Details

- Database name: `StuDB`
- Table name: `Stu`

| Column | Data Type | Description |
|---|---|---|
| id | INTEGER | Primary key, auto increment |
| name | TEXT | Student name |
| age | INTEGER | Student age |

## SQL Commands Reference

### CREATE TABLE

```sql
CREATE TABLE IF NOT EXISTS Stu (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT,
    age INTEGER
);
```

### INSERT

```sql
INSERT INTO Stu(name, age) VALUES('Khalid', 20);
```

### SELECT

```sql
SELECT * FROM Stu;
```

### UPDATE

```sql
UPDATE Stu SET name='Rahul', age=21 WHERE id=1;
```

### DELETE

```sql
DELETE FROM Stu WHERE id=1;
```

## How to Execute

1. Open the practical in an Android Studio project.
2. Enter student name and positive age.
3. Click INSERT to save a record.
4. Click DISPLAY RECORDS to view saved records.
5. Enter student ID, name and age to update a record.
6. Enter student ID to delete a record.

## Expected Output

The application displays four buttons for Insert, Display, Update and Delete. Student records are displayed in the TextView with their ID, name and age.

## Screenshot

Add an actual Android emulator screenshot after running the practical.

## Common Errors and Fixes

| Error | Solution |
|---|---|
| No such table | Check the table creation SQL |
| Invalid age | Enter a positive numeric age |
| Record not found | Verify the student ID |
| App crashes | Verify XML IDs match Java IDs |
| Database not opening | Check database initialization |

## Learning Outcomes

- Understand SQLite database creation.
- Create database tables.
- Insert and retrieve records.
- Update and delete records.
- Use SQLiteDatabase, ContentValues and Cursor.

---
**Android Programming Practical | Diploma Level**