package com.example.studentportal.controller;

import com.example.studentportal.dto.StudentDTO;
import com.example.studentportal.service.StudentService;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    private StudentService studentService;

    // ──────────────────────────────────────────────────────────────────────────
    //  POST /api/students
    //  Add a new student. Returns 201 CREATED on success.
    // ──────────────────────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<StudentDTO> addStudent(@Valid @RequestBody StudentDTO dto) {
        log.info("POST /api/students — creating student: {}", dto.getName());
        StudentDTO created = studentService.addStudent(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);   // 201
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  GET /api/students
    //  Fetch all students. Supports optional ?name= search query.
    //  Returns 200 OK.
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents(
            @RequestParam(required = false) String name) {

        if (name != null && !name.isBlank()) {
            log.info("GET /api/students?name={}", name);
            return ResponseEntity.ok(studentService.searchByName(name));
        }

        log.info("GET /api/students — fetching all");
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  GET /api/students/{id}
    //  Fetch a single student by ID. Returns 200 OK or 404 NOT FOUND.
    // ──────────────────────────────────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        log.info("GET /api/students/{}", id);
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  PUT /api/students/{id}
    //  Update an existing student. Returns 200 OK or 404 NOT FOUND.
    // ──────────────────────────────────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO dto) {

        log.info("PUT /api/students/{}", id);
        return ResponseEntity.ok(studentService.updateStudent(id, dto));
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  DELETE /api/students/{id}
    //  Delete a student. Returns 200 OK with a message, or 404 NOT FOUND.
    // ──────────────────────────────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        log.info("DELETE /api/students/{}", id);
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student with ID " + id + " deleted successfully.");
    }
}
