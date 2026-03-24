package com.smartattendance.core.controller;

import com.smartattendance.core.entity.Attendance;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.repository.StudentRepository;
import com.smartattendance.core.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/mark-attendance")
    public ResponseEntity<?> markAttendance(@RequestBody Map<String, String> payload) {
        String studentIdStr = payload.get("studentId");
        String qrCodeData = payload.get("qrCodeData");

        Student student = studentRepository.findById(Long.valueOf(studentIdStr)).orElse(null);
        if (student == null)
            return ResponseEntity.badRequest().body("Student not found");

        String result = attendanceService.markAttendance(student, qrCodeData);
        if ("Success".equals(result)) {
            return ResponseEntity.ok(Map.of("message", "Attendance marked successfully"));
        }
        return ResponseEntity.badRequest().body(result);
    }

    @GetMapping("/history/{studentId}")
    public List<Attendance> getAttendanceHistory(@PathVariable Long studentId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        if (student == null)
            return List.of();
        return attendanceService.getStudentHistory(student);
    }
}
