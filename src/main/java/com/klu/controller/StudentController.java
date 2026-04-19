package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.service.StudentService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {

    @Autowired
    StudentService service;

    // POST → Add
    @PostMapping("/students")
    public ResponseEntity<Student> add(@RequestBody Student s) {
        return ResponseEntity.ok(service.addStudent(s));
    }

    // GET → Retrieve
    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    // PUT → Update
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> update(@PathVariable int id, @RequestBody Student s) {
        return ResponseEntity.ok(service.updateStudent(id, s));
    }

    // DELETE → Delete
    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> delete(@PathVariable int id) {
        service.deleteStudent(id);
        return ResponseEntity.ok("Deleted");
    }
}