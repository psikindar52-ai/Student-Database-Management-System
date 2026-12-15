## Student Database Management System – Desktop Application

## 1. Overview
The Desktop Application is a Java Swing application connected to a MySQL database. It provides a graphical interface to add, display, search, update, and delete student records.

## 2. Features
-> Add Student: Save a new student record.
-> Display Students: View all student records in a table.
-> Search Student: Find a student using Student ID.
-> Update Student:Edit the details of an existing student.
-> Delete Student: View a student's details and confirm before deleting the record.
-> Duplicate ID Check: Show a warning if the Student ID already exists.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application programming language |
| Java Swing | Desktop graphical user interface |
| JDBC | Connect Java to MySQL |
| MySQL | Store student records |
| MySQL Connector/J | JDBC driver for MySQL |

## 4. Requirements

Install or prepare the following:

1. Java JDK  – required to compile and run the Java application.
2. Java IDE  – IntelliJ IDEA or another Java IDE.
3. MySQL Server  – stores the student database.
4. MySQL Connector/J  – JDBC driver required by the application.
5. Database and table – create the database and `student_record` table described below.

The project archive contains Java source files and IDE output files.
It does not include the MySQL server or a database export.

## 5. Database Configuration

The connection settings are in `DB_connection.java`.

Current source-code settings:
```java
String DB = "student_databas";
String user = "root";
String pass = "";
String url = "jdbc:mysql://localhost:3306/" + DB;
```

->Important:
The database name in the Java source currently has a trailing space (`student_databas `), while the PHP application uses `student_databas` without a trailing space. Remove the extra space in `DB_connection.java` so both applications connect to the same database:

```java
String DB = "student_databas";
```

Change the username and password if your local MySQL configuration is different.

The desktop code uses a table named `student_record` with these columns:

| Column | Used for |
|---|---|
| `Student_Id` | Student ID |
| `Name` | Student name |
| `PhoneNo` | Phone number |
| `DOB` | Date of birth |
| `Course` | Course |
| `Area` | Area |

The source code expects the Student ID to be unique. Configure it as the primary key in MySQL.

Example table definition (confirm the data types and lengths you need before using it):

```sql
CREATE DATABASE student_databas;
USE student_databas;

CREATE TABLE student_record (
    Student_Id INT PRIMARY KEY,
    Name VARCHAR(100),
    PhoneNo VARCHAR(20),
    DOB VARCHAR(20),
    Course VARCHAR(100),
    Area VARCHAR(100)
);
```

## 6. Installation and Setup

1. Install Java JDK and MySQL Server.
2. Start the MySQL Server.
3. Create the `student_databas` database and `student_record` table.
4. Add MySQL Connector/J to the Java project's libraries or classpath.
5. Open the project in IntelliJ IDEA or another Java IDE.
6. Open `DB_connection.java` and check the database name, username, and password. Remove the extra space after the database name.
7. Build the project.

## 7. How to Run

1. Open `Main.java` in your IDE.
2. Run the `main()` method.
3. The Student Database Management System window should open.
4. Use the application buttons to add, display, search, update, or delete student records.

## 8. Main Source Files

| File | Purpose |
|---|---|
| `Main.java` | Starts the desktop application. |
| `AppGUI.java` | Creates the GUI and handles button actions and database operations. |
| `DB_connection.java` | Creates the MySQL database connection. |
| `Table.java` | Converts database query results into a table model for display. |

## IMAGES
![img.png](img.png)
# ADD BUTTON -> STUDENT INFORMATION
![img_1.png](img_1.png)
# DISPLAY BUTTON -> STUDENT DETAIL 
![img_2.png](img_2.png)
# SEARCH BUTTON -> SEARCH ID
![img_3.png](img_3.png)
# UPDATE BUTTON -> MODIFY THEIR DETAIL
![img_5.png](img_5.png)
![img_7.png](img_7.png)
![img_8.png](img_8.png)
# DELETE BUTTON
![img_9.png](img_9.png)
![img_10.png](img_10.png)
![img_11.png](img_11.png)

# Student Database Management System - Web Application

## 1. Overview
The Web Application is a PHP page that connects to a MySQL database.
It allows a user to search for a student by Student ID and view the matching student information in a web browser.

## 2. Features
- Enter a Student ID in the search field.
- Search for the student in the MySQL database.
- Display Student ID, name, date of birth, phone number, and area.
- Show a message if the entered Student ID is not found.
- Use a prepared SQL statement for the search query.
- Escape displayed database values with `htmlspecialchars()`.

## 3. Technologies Used
| Technology | Purpose |


| PHP | Server-side programming |
| MySQL | Store student records |
| HTML | Web page structure |
| CSS | Page design and styling |
| Apache | Web server, usually provided by XAMPP |

## 4. Requirements
1. XAMPP – provides Apache and MySQL for a local development setup.
2. PHP – included with XAMPP.
3. MySQL or MariaDB – database server included with XAMPP.
4. Web browser – such as Chrome, Firefox, or Edge.
5. Project file – the `index.php` file.

## 5. Database Configuration
The database settings are at the beginning of `index.php`.

Current source-code settings:
```php
$host = "localhost";
$user = "root";
$pass = "";
$dbname = "student_databas";
```

Change these values if your local MySQL username, password, or database name is different.

The PHP page searches a table named `student_record` and reads these columns:
- `Student_id`
- `Name`
- `DOB`
- `PhoneNo`
- `Area`

The table is shared with the desktop application. The desktop application also uses a `Course` column.

Example table definition (confirm the data types and lengths you need before using it):

```sql
CREATE DATABASE student_databas;
USE student_databas;

CREATE TABLE student_record (
    Student_Id INT PRIMARY KEY,
    Name VARCHAR(100),
    PhoneNo VARCHAR(20),
    DOB VARCHAR(20),
    Course VARCHAR(100),
    Area VARCHAR(100)
);
```

If you already created the database and table for the desktop application,
you do not need to create them again. Make sure the table has the columns listed above.

## 6. Installation and Setup with XAMPP
1. Install XAMPP.
2. Open the XAMPP Control Panel.
3. Start --Apache-- and --MySQL--.
4. Open the XAMPP `htdocs` folder.
5. Create a project folder, for example `student-database`.
6. Copy `index.php` into that folder.
7. Create the `student_databas` database and `student_record` table using phpMyAdmin or the MySQL command line.
8. Check the database settings at the top of `index.php`.

## 7. How to Run
1. Make sure Apache and MySQL are running in XAMPP.
2. Open a web browser.
3. Visit:

```text
http://localhost/web-ui/
```

4. Enter a Student ID.
5. Select --Search--to view the matching record.

If you use a different folder name under `htdocs`, replace `web-ui` in the URL with that folder name.

## 8. Main Source File
| File | Purpose |
|---|---|
| `index.php` | Connects to MySQL, searches for a student by ID, and displays the result in an HTML page. |



# web-ui
![img.png](web-ui/img.png)
# SEARCH BUTTON
![img_1.png](web-ui/img_1.png)

