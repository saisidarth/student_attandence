package com.smartattendance.core.service;

import com.smartattendance.core.entity.Admin;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.repository.AdminRepository;
import com.smartattendance.core.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Optional<Admin> loginAdmin(String username, String password) {
        return adminRepository.findByUsername(username)
                .filter(admin -> admin.getPassword().equals(password));
    }

    public Optional<Student> loginStudent(String email, String password) {
        return studentRepository.findByEmail(email)
                .filter(student -> student.getPassword().equals(password));
    }

    public Student registerStudent(Student student) {
        return studentRepository.save(student);
    }
}
