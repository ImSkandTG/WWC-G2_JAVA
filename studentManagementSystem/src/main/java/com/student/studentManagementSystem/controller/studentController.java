package com.student.studentManagementSystem.controller;

import com.student.studentManagementSystem.model.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;


@RestController
@RequestMapping(path = "/student")
public class studentController {
    private final ArrayList<Student> studentList = new ArrayList<>();

    public boolean isIdPresent(int id) {
        for (Student student : studentList) {
            if (student.getId()==id) return true;
        }
        return false;
    }


    @PostMapping(path = "/register")
    public ResponseEntity<?> register(@RequestBody Student student) {
        if (isIdPresent(student.getId())) {
            return ResponseEntity.status(409)
                    .header("CONFLICT")
                    .body("Duplicate ID Not Allowed");
        } else if (student.getName() == null || student.getName().isEmpty() || student.getCourse() == null || student.getCourse().isEmpty()) {
            return ResponseEntity.status(400)
                    .header("BAD REQUEST")
                    .body("Name or Course fields cannot be empty or Null");
        }
        studentList.add(student);
        return ResponseEntity.status(201)
                .header("CREATED")
                .body("Registration Successful");
    }

    @GetMapping(path = "/find/{id}")
    public ResponseEntity<?> findById(@PathVariable int id) {
        if (isIdPresent(id)) {
            return ResponseEntity.status(404)
                    .header("NOT FOUND")
                    .body("Id Not Found");
        }
        for (Student student : studentList) {
            if (student.getId()==id) {
                return ResponseEntity.status(200)
                        .header("STUDENT FOUND")
                        .body(student);
            }
        }
        return ResponseEntity.status(404)
                .header("NOT FOUND")
                .body("Id Not Found");
    }

    @GetMapping(path = "/getAllStudents")
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.status(200)
                .header("OK")
                .body(studentList);
    }

    @DeleteMapping(path = "/deleteStudent/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        if (!isIdPresent(id)) {
            return ResponseEntity.status(404)
                    .header("NOT FOUND")
                    .body("ID Not Found");
        }
        studentList.removeIf(it -> it.getId() == id);
        return ResponseEntity.status(200)
                .header("OK")
                .body("Deletion Successful");
    }
}
