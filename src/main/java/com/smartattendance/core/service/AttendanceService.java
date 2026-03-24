package com.smartattendance.core.service;

import com.smartattendance.core.entity.Attendance;
import com.smartattendance.core.entity.QRSession;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.repository.AttendanceRepository;
import com.smartattendance.core.repository.QRSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private QRSessionRepository qrSessionRepository;

    public String markAttendance(Student student, String qrCodeData) {
        Optional<QRSession> sessionOpt = qrSessionRepository.findByQrCodeData(qrCodeData);

        if (sessionOpt.isEmpty()) {
            return "Invalid QR Code";
        }

        QRSession session = sessionOpt.get();
        if (!session.isActive() || session.getExpiresAt().isBefore(LocalDateTime.now())) {
            return "QR Code Expired";
        }

        Optional<Attendance> existing = attendanceRepository.findByStudentAndQrSession(student, session);
        if (existing.isPresent()) {
            return "Attendance already marked";
        }

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setQrSession(session);
        attendance.setTimestamp(LocalDateTime.now());
        attendanceRepository.save(attendance);

        return "Success";
    }

    public List<Attendance> getStudentHistory(Student student) {
        return attendanceRepository.findByStudent(student);
    }

    public List<Attendance> getSessionRecords(QRSession session) {
        return attendanceRepository.findByQrSession(session);
    }
}
