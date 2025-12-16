
CREATE DATABASE smart_university;
USE smart_university;

-- students
CREATE TABLE students (
    student_id   VARCHAR(20) PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    email        VARCHAR(100),
    phone        VARCHAR(30),
    program      VARCHAR(100),
    year_level   INT,
    card_number  VARCHAR(50),
    level        VARCHAR(20),
    gpa          DOUBLE
);

-- faculty
CREATE TABLE faculty (
    faculty_id    VARCHAR(20) PRIMARY KEY,
    name          VARCHAR(100) NOT NULL,
    email         VARCHAR(100),
    phone         VARCHAR(30),
    department    VARCHAR(100),
    salary        DOUBLE,
    faculty_rank  VARCHAR(50),
    office_room   VARCHAR(50),
    research_area VARCHAR(200)
);

-- staff
CREATE TABLE staff (
    staff_id   VARCHAR(20) PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    email      VARCHAR(100),
    phone      VARCHAR(30),
    position   VARCHAR(100),
    salary     DOUBLE,
    staff_type VARCHAR(50)
);

-- departments
CREATE TABLE departments (
    dept_id   INT AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(100) UNIQUE,
    building  VARCHAR(100),
    budget    DOUBLE
);

-- courses
CREATE TABLE courses (
    course_code   VARCHAR(20) PRIMARY KEY,
    title         VARCHAR(150) NOT NULL,
    credit_hours  INT,
    capacity      INT,
    course_type   VARCHAR(20),
    department    VARCHAR(100),
    instructor_id VARCHAR(20)
);

-- enrollment
CREATE TABLE enrollment (
    enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id    VARCHAR(20) NOT NULL,
    course_code   VARCHAR(20) NOT NULL,
    term          VARCHAR(20),
    grade         VARCHAR(5),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_code) REFERENCES courses(course_code)
);

-- library_books
CREATE TABLE library_books (
    isbn        VARCHAR(20) PRIMARY KEY,
    title       VARCHAR(150),
    author      VARCHAR(100),
    is_borrowed BOOLEAN DEFAULT FALSE,
    borrowed_by VARCHAR(20)
);

-- library_transactions
CREATE TABLE library_transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    isbn           VARCHAR(20) NOT NULL,
    borrower_id    VARCHAR(20) NOT NULL,
    borrow_date    DATETIME DEFAULT CURRENT_TIMESTAMP,
    return_date    DATETIME NULL,
    FOREIGN KEY (isbn) REFERENCES library_books(isbn)
);

-- payments
CREATE TABLE payments (
    payment_id   INT AUTO_INCREMENT PRIMARY KEY,
    person_id    VARCHAR(20) NOT NULL,
    person_role  VARCHAR(20),
    amount       DOUBLE NOT NULL,
    description  VARCHAR(255),
    payment_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

/*
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS enrollment;
DROP TABLE IF EXISTS courses;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS faculty;
DROP TABLE IF EXISTS staff;
DROP TABLE IF EXISTS departments;
DROP TABLE IF EXISTS library_transactions;
DROP TABLE IF EXISTS library_books;
DROP TABLE IF EXISTS payments;

SET FOREIGN_KEY_CHECKS = 1;
*/ 
-- these statements have been mentioned to reset the code anc check java code implementation