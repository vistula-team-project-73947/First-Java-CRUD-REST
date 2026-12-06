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
| GET | /api/students/statistics | Get student statistics |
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

## Student Statistics Endpoint

Method and URL:

    GET /api/students/statistics

Sample response:

    {
      "totalStudents": 10,
      "contributorStudentId": "68899"
    }

`totalStudents` is calculated at request time with the
`count()` method of `StudentRepository`, so it always reflects
the real number of rows in the H2 database and never a
hardcoded value. `contributorStudentId` returns the Student ID
of the partner who implemented this endpoint.

Example request:

    curl http://localhost:8080/api/students/statistics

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

Partner: Muhammadjon Negmatov, Student ID 68899.

Contribution of Muhammadjon Negmatov (68899):

- Implemented the `GET /api/students/statistics` endpoint
  in `StudentRestController`.
- `totalStudents` is computed from the database through
  `StudentRepository.count()`, with `contributorStudentId`
  fixed to `68899`.
- Added `StudentRestControllerTest` covering HTTP 200,
  the contributor Student ID, the dynamic database count
  and the empty-database case.
- Documented the endpoint in this README.
- Work delivered on branch `feature/student-statistics-68899`.

### Pull Requests

- Partner contribution (merged):
  https://github.com/vistula-team-project-73947/First-Java-CRUD-REST/pull/1

- Reciprocal contribution: Pending because the partner
  has not made a Java REST extension repository available.

## Automated Test Results

Run the tests using:

    .\mvnw.cmd test

Results:
- Tests run: 5
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

