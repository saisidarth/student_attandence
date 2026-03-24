package com.smartattendance.core.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String feeStatus; // Paid, Pending
    private String examResults; // GPA or Grade
    private String recentPayments; // Last payment info
    private String currentSemester; // e.g., Semester 6
    private String enrolledCourses; // comma separated
    private String gpaHistory; // e.g., "S1: 3.5, S2: 3.7"
    private String weeklySchedule; // JSON or formatted string
    private String subjectAttendance; // e.g., "AI:95%, DBMS:88%"

    public Student() {
    }

    public Student(Long id, String studentId, String name, String email, String password, String feeStatus,
            String examResults, String recentPayments, String currentSemester, String enrolledCourses,
            String gpaHistory, String weeklySchedule, String subjectAttendance) {
        this.id = id;
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.feeStatus = feeStatus;
        this.examResults = examResults;
        this.recentPayments = recentPayments;
        this.currentSemester = currentSemester;
        this.enrolledCourses = enrolledCourses;
        this.gpaHistory = gpaHistory;
        this.weeklySchedule = weeklySchedule;
        this.subjectAttendance = subjectAttendance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFeeStatus() {
        return feeStatus;
    }

    public void setFeeStatus(String feeStatus) {
        this.feeStatus = feeStatus;
    }

    public String getExamResults() {
        return examResults;
    }

    public void setExamResults(String examResults) {
        this.examResults = examResults;
    }

    public String getRecentPayments() {
        return recentPayments;
    }

    public void setRecentPayments(String recentPayments) {
        this.recentPayments = recentPayments;
    }

    public String getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(String currentSemester) {
        this.currentSemester = currentSemester;
    }

    public String getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(String enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public String getGpaHistory() {
        return gpaHistory;
    }

    public void setGpaHistory(String gpaHistory) {
        this.gpaHistory = gpaHistory;
    }

    public String getWeeklySchedule() {
        return weeklySchedule;
    }

    public void setWeeklySchedule(String weeklySchedule) {
        this.weeklySchedule = weeklySchedule;
    }

    public String getSubjectAttendance() {
        return subjectAttendance;
    }

    public void setSubjectAttendance(String subjectAttendance) {
        this.subjectAttendance = subjectAttendance;
    }
}
