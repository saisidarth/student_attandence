package com.smartattendance.core.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "qr_session_id", nullable = false)
    private QRSession qrSession;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    public Attendance() {
    }

    public Attendance(Long id, Student student, QRSession qrSession, LocalDateTime timestamp) {
        this.id = id;
        this.student = student;
        this.qrSession = qrSession;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public QRSession getQrSession() {
        return qrSession;
    }

    public void setQrSession(QRSession qrSession) {
        this.qrSession = qrSession;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
