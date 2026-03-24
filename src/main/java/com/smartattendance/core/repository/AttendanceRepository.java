package com.smartattendance.core.repository;

import com.smartattendance.core.entity.Attendance;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.entity.QRSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudent(Student student);

    List<Attendance> findByQrSession(QRSession qrSession);

    Optional<Attendance> findByStudentAndQrSession(Student student, QRSession qrSession);
}
