Expense Tracker REST API - Spring Boot

A simple and clean RESTful API built with Java, Spring Boot, Spring Data JPA and MySQL to manage daily expenses. You can add, view, update, delete expenses and get total spending.


Features


Create a new expense
Get all expenses
Get expense by ID
Update expense by ID
Delete expense by ID
Get total of all expenses
MySQL database integration
Clean Layered Architecture - Controller, Service, Repository


Tech Stack


Language: Java 17
Framework: Spring Boot
Spring Web, Spring Data JPA, Hibernate
Database: MySQL
Build Tool: Maven
Tool: Postman for API testing


Project Structure


src/main/java/com/expense_tracker/Expense_tracker
. controller / Controller.java - Handles all HTTP requests
. service / ExpenseService.java - Business logic
. repository / ExpenseRepository.java - Database access
. model / Expense.java - Entity classExpenseTrackerApplication.java - Main class


API Endpoints


Method - Endpoint - Description
POST - /expense - Create new expense
GET - /expense - Get all expenses
GET - /expense/{id} - Get expense by ID
PUT - /expense/{id} - Update expense by ID
DELETE - /expense/{id} - Delete expense by ID
GET - /expense/total - Get total expenses


How To Run This Project


Step 1 - Clone the repo
git clone github.com

Step 2 - Create Database in MySQL
CREATE DATABASE expense_db;

Step 3 - Update application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/expense_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

Step 4 - Run the project
mvn spring-boot:run
OR VS Code me Run button se chalao


URL:- 
localhost:8080/expense

Example - Create Expense


POST - localhost:8080

Body JSON:
{
  "title": "Lunch",
  "amount": 250.0,
  "expenseDate": "2026-12-11"
}
Response:
{
  "id": 1,
  "title": "Lunch",
  "amount": 250.0,
  "expenseDate": "2026-12-11"
}


Example - Get Total

GET - localhost:8080/expense/total

Response:
250.0

Test for YOLO
