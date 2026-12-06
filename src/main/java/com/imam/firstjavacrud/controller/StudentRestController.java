package com.imam.firstjavacrud.controller;

import com.imam.firstjavacrud.model.Student;
import com.imam.firstjavacrud.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.net.URI;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private static final String CONTRIBUTOR_STUDENT_ID = "68899";

    private final StudentRepository repository;

    public StudentRestController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/students")
    public List<Student> getStudents(
            @RequestParam(required = false) String name) {

        if (name == null || name.isBlank()) {
            return repository.findAll();
        }

        return repository.findAll().stream()
                .filter(s -> s.getName() != null &&
                        s.getName().toLowerCase(Locale.ROOT)
                        .contains(name.toLowerCase(Locale.ROOT)))
                .toList();
    }

    @GetMapping("/students/statistics")
    public Map<String, Object> getStatistics() {
        return Map.of(
                "totalStudents", repository.count(),
                "contributorStudentId", CONTRIBUTOR_STUDENT_ID
        );
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/students")
    public ResponseEntity<Student> createStudent(
            @RequestBody Student student) {

        if (!isValid(student)) {
            return ResponseEntity.badRequest().build();
        }

        Student saved = repository.save(new Student(
                student.getName(),
                student.getEmail(),
                student.getCourse()
        ));

        return ResponseEntity.created(
                URI.create("/api/students/" + saved.getId()))
                .body(saved);
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student updated) {

        if (!isValid(updated)) {
            return ResponseEntity.badRequest().build();
        }

        return repository.findById(id).map(student -> {
            student.setName(updated.getName());
            student.setEmail(updated.getEmail());
            student.setCourse(updated.getCourse());

            return ResponseEntity.ok(repository.save(student));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/info")
    public Map<String, String> getInfo() {
        return Map.of(
                "studentId", "73947",
                "applicationName", "First Java CRUD REST",
                "version", "1.0.0"
        );
    }

    private boolean isValid(Student student) {
        return student != null &&
                student.getName() != null &&
                !student.getName().isBlank() &&
                student.getEmail() != null &&
                student.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$") &&
                student.getCourse() != null &&
                !student.getCourse().isBlank();
    }
}
