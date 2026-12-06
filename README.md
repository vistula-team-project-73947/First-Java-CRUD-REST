# First Java CRUD - REST API Extension

## Student Information

- Name: Imam Hossain
- Student ID: 73947
- University: Vistula University
- Course: Team Project - IT
- Version: 1.0.0

## Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- H2 Database
- Thymeleaf
- Maven
- REST API and JSON

## Running the Application

Requirements: Java 21 and Git.

Clone the repository:

    git clone https://github.com/vistula-team-project-73947/First-Java-CRUD-REST.git
    cd First-Java-CRUD-REST

Start the application on Windows:

    .\mvnw.cmd spring-boot:run

Open http://localhost:8080/

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| POST | /api/students | Create student |
| PUT | /api/students/{id} | Update student |
| DELETE | /api/students/{id} | Delete student |
| GET | /api/students?name=John | Filter by name |
| GET | /api/info | Application information |

## Example Requests

Get all students:

    curl http://localhost:8080/api/students

Filter students:

    curl "http://localhost:8080/api/students?name=John"

Create a student using POST /api/students with JSON:

    {
      "name": "John Smith",
      "email": "john@example.com",
      "course": "Computer Science"
    }

Update a student using PUT /api/students/{id}
with the updated JSON body.

Delete a student:

    curl -X DELETE http://localhost:8080/api/students/1

## HTTP Status Codes

- 200 OK
- 201 Created
- 204 No Content
- 400 Bad Request
- 404 Not Found

## Architecture

The graphical interface and REST controller use the
same StudentRepository and H2 database.

## Testing

The CRUD operations, name filtering, application
information and HTTP error responses were tested locally
using PowerShell and curl.

Screenshots are stored in the doc directory.

## Team Collaboration

Partner: Muhammadjon Negmatov (68899).

Statistics endpoint and merged Pull Request links
will be added after partner contributions are completed.
