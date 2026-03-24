package com.smartattendance.core.controller;

import com.smartattendance.core.entity.ClassModule;
import com.smartattendance.core.entity.QRSession;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.entity.Attendance;
import com.smartattendance.core.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private ClassService classService;

    @Autowired
    private QRService qrService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private ReportService reportService;

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @GetMapping("/classes")
    public List<ClassModule> getAllClasses() {
        return classService.getAllClasses();
    }

    @PostMapping("/classes")
    public ClassModule addClass(@RequestBody ClassModule classModule) {
        return classService.saveClass(classModule);
    }

    @PostMapping("/generate-qr")
    public ResponseEntity<?> generateQRCode(@RequestBody Map<String, Object> payload) throws Exception {
        Long classId = Long.valueOf(payload.get("classId").toString());
        int duration = Integer.parseInt(payload.get("duration").toString());

        List<ClassModule> classes = classService.getAllClasses();
        ClassModule classModule = classes.stream().filter(c -> c.getId().equals(classId)).findFirst().orElse(null);

        if (classModule == null)
            return ResponseEntity.badRequest().body("Class not found");

        QRSession session = qrService.createSession(classModule, duration);
        String qrImage = qrService.generateQRCodeBase64(session.getQrCodeData());

        return ResponseEntity.ok(Map.of("qrImage", qrImage, "sessionId", session.getId()));
    }

    @GetMapping("/report/export")
    public ResponseEntity<InputStreamResource> exportAttendance() throws IOException {
        List<Attendance> allAttendance = attendanceService.getSessionRecords(null); // Get all for now or filter
        // Note: For simplicity, I'll allow getting all attendance for now.
        ByteArrayInputStream in = reportService.exportToExcel(allAttendance);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=attendance_report.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(
                        MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(new InputStreamResource(in));
    }
}
