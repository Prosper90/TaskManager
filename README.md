#Task Management System
A simple RESTful API for managing tasks with full CRUD operations, built with Spring Boot and MySQL.
Features

✅ Create new tasks </br>
✅ Get all tasks </br>
✅ Get a single task by ID </br>
✅ Update existing tasks </br>
✅ Delete tasks </br>
✅ MySQL database persistence using JPA/Hibernate </br>

##Tech Stack

* Java 17 </br>
* Spring Boot 4.0.0 </br>
* Spring Data JPA (ORM) </br>
* MySQL 8.0 </br>
* Maven (Build tool) </br>
* JUnit 5 & Mockito (Testing) </br>

##Prerequisites

Java 17 or higher
MySQL 8.0 or higher
Maven 3.6+ (or use the Maven wrapper included)

##Getting Started

1. Clone the Repository

```console 
 git clone https://github.com/yourusername/taskManagement.git
 ```
 cd taskManagement

2. Configure Database

Create a MySQL database: 

```console 
sql 

CREATE DATABASE taskmanagement;
```

Update src/main/resources/application.properties with your MySQL credentials:

```bash
properties

spring.datasource.url=jdbc:mysql://localhost:3306/taskmanagement
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

3. Run the Application

Using Maven:

```bash
mvn clean install
mvn spring-boot:run
```

Or using your IDE:

Import the project as a Maven project
Run TaskManagementApplication.java as a Java Application

The application will start on http://localhost:8080

######API Endpoints

Method	 &nbsp; &nbsp; &nbsp;	Endpoint &nbsp; &nbsp; &nbsp;  Description
________________________________________________________________

GET &nbsp; &nbsp; &nbsp;  /getTasks &nbsp; &nbsp; &nbsp;  Get all tasks </br>
_____________________________________________________________________________

GET &nbsp; &nbsp; &nbsp; /getTasks/{id} &nbsp;   Get a task by ID</br>
________________________________________________________________________

POST &nbsp; &nbsp; /createTask &nbsp; &nbsp; Create a new task </br>
_______________________________________________________________________

PUT &nbsp; &nbsp; &nbsp; /updateTask/{id} &nbsp; Update a task </br>
______________________________________________________________________

DELETE &nbsp; &nbsp; /deleteTask/{id} &nbsp; &nbsp; Delete a task </br>

####Example Request (Create Task)

```bash
json

POST http://localhost:8080/createTask
Content-Type: application/json

{
    "name": "Complete Spring Boot",
    "task": "Finish learning Spring Boot basics",
    "isDone": false,
    "willExpire": "2025-12-31T23:59:59"
}
```

####Example Response

```bash
json

{
    "id": 1,
    "name": "Complete Spring Boot",
    "task": "Finish learning Spring Boot basics",
    "isDone": false,
    "willExpire": "2025-12-31T23:59:59"
}
```

####Running Tests

```bash
mvn test
```

####Project Structure

```bash
taskManagement/
├── src/
│   ├── main/
│   │   ├── java/com/tasking/management/
│   │   │   ├── controller/
│   │   │   │   └── TaskController.java
│   │   │   ├── service/
│   │   │   │   └── TaskService.java
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   ├── model/
│   │   │   │   └── Task.java
│   │   │   └── TaskManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/tasking/management/
│           └── service/
│               └── TaskServiceTests.java
└── pom.xml
```

What I Learned

Spring Boot application structure and configuration
Building RESTful APIs with Spring MVC
Database integration with JPA/Hibernate
Repository pattern for data access
Service layer for business logic
Unit testing with JUnit and Mockito
Component scanning and dependency injection

Future Improvements

 Add user authentication (Spring Security)
 Implement pagination for task lists
 Add task categories/tags
 Add due date notifications
 Deploy to cloud (AWS/Heroku)
 Add Swagger documentation


Note: This is a learning project built to understand Spring Boot fundamentals.Please review and openly criticize 