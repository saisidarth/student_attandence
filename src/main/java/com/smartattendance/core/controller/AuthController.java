package com.smartattendance.core.controller;

import com.smartattendance.core.entity.Admin;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/admin/login")
    public ResponseEntity<?> adminLogin(@RequestParam String username, @RequestParam String password) {
        Optional<Admin> admin = authService.loginAdmin(username, password);
        if (admin.isPresent()) {
            return ResponseEntity.ok(admin.get());
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping("/student/login")
    public ResponseEntity<?> studentLogin(@RequestParam String email, @RequestParam String password) {
        Optional<Student> student = authService.loginStudent(email, password);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping("/student/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {
        return ResponseEntity.ok(authService.registerStudent(student));
    }
}
