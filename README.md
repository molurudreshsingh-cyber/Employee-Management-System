# Employee Management System

This is a desktop-based Employee Management System built using **Java Swing**, **JDBC**, and **MySQL**. I developed this project to strengthen my understanding of Java desktop applications, database connectivity, and CRUD operations.

The application provides a simple graphical interface where users can add, search, update, view, and delete employee records.

## Features

- ➕ Add Employee
- 🔍 Search Employee by ID
- 📋 View All Employees
- ✏️ Update Employee Details
- 🗑️ Delete Employee
- 💾 MySQL Database Integration using JDBC
- 🖥️ Java Swing GUI

## Tech Stack

- Java
- Java Swing
- JDBC
- MySQL
- Eclipse IDE

## Project Structure

```
Employee-Management-System
│
├── src
│   ├── app
│   ├── Dao
│   ├── database
│   ├── model
│   └── ui
│
├── database.sql
├── README.md
└── .gitignore
```

## Database Setup

Create a MySQL database and run the following SQL script:

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employee (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    gender VARCHAR(20),
    age INT,
    department VARCHAR(100),
    salary DOUBLE
);
```

Update your database credentials in `Dbconnection.java` before running the project.

## How to Run

1. Clone the repository

```bash
git clone https://github.com/molurudreshsingh-cyber/Employee-Management-System.git
```

2. Open the project in Eclipse.
3. Add the MySQL JDBC Driver.
4. Create the database and table.
5. Update your MySQL username and password in `Dbconnection.java`.
6. Run `Main.java`.

## Screenshots

Screenshots will be added soon.

## What I Learned

While building this project, I learned:

- Building desktop applications using Java Swing
- Connecting Java applications to MySQL using JDBC
- Performing CRUD operations
- Applying Object-Oriented Programming concepts
- Organizing Java projects using packages
- Handling exceptions and user input

## Future Improvements

- Login Authentication
- Input Validation
- Search Employee by Name
- Better UI Design
- Export Data to Excel/PDF
- Dashboard with Employee Statistics

## Author

**Rudresh Singh**

GitHub: https://github.com/molurudreshsingh-cyber

If you have any suggestions or feedback, feel free to connect with me.

---

⭐ If you like this project, consider giving it a star.
