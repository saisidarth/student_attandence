package com.smartattendance.core.config;

import com.smartattendance.core.entity.Admin;
import com.smartattendance.core.entity.ClassModule;
import com.smartattendance.core.entity.Student;
import com.smartattendance.core.repository.AdminRepository;
import com.smartattendance.core.repository.ClassRepository;
import com.smartattendance.core.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MockDataInitializer {

    @Bean
    public CommandLineRunner initData(AdminRepository adminRepo, StudentRepository studentRepo,
            ClassRepository classRepo) {
        return args -> {
            if (adminRepo.count() == 0) {
                adminRepo.save(new Admin(null, "admin", "admin123", "System Admin"));
            }
            if (studentRepo.count() == 0) {
                studentRepo.save(new Student(null, "S101", "John Doe", "john@example.com", "pass123", "Paid", "3.85",
                        "$500 - Jan 2024",
                        "Semester 6", "Artificial Intelligence, Database Systems, Web Security, Operating Systems",
                        "Sem 1: 3.50, Sem 2: 3.65, Sem 3: 3.80, Sem 4: 3.75, Sem 5: 3.85",
                        "Mon: AI (10 AM); Tue: DBMS (11 AM); Wed: Web (9 AM); Thu: OS (2 PM); Fri: Lab (10 AM)",
                        "Artificial Intelligence: 92%, Database Systems: 85%, Web Security: 90%, Operating Systems: 88%"));
                studentRepo.save(new Student(null, "S102", "Jane Smith", "jane@example.com", "pass123", "Pending",
                        "4.00", "$450 - Dec 2023",
                        "Semester 4", "Data Structures, Advanced Java, Discrete Math, Quantum Physics",
                        "Sem 1: 3.90, Sem 2: 4.00, Sem 3: 4.00",
                        "Mon: Java (9 AM); Tue: DSA (10 AM); Wed: Math (11 AM); Thu: Physics (1 PM); Fri: Project (2 PM)",
                        "Data Structures: 98%, Advanced Java: 100%, Discrete Math: 95%, Quantum Physics: 92%"));
                studentRepo.save(new Student(null, "S103", "Anurag Student", "23eg107a52@anurag.edu.in", "Chinnu@2930",
                        "Paid", "3.92", "$600 - Feb 2024",
                        "Semester 4", "Operating Systems, Computer Networks, Software Engineering, Machine Learning",
                        "Sem 1: 3.80, Sem 2: 3.95, Sem 3: 4.00",
                        "Mon: OS (9 AM); Tue: CN (10 AM); Wed: SE (11 AM); Thu: ML (1 PM); Fri: Seminar (2 PM)",
                        "Operating Systems: 95%, Computer Networks: 92%, Software Engineering: 94%, Machine Learning: 91%"));
            }
            if (classRepo.count() == 0) {
                classRepo.save(new ClassModule(null, "Computer Science 101", "Dr. Alan Turing"));
                classRepo.save(new ClassModule(null, "Mathematics II", "Prof. Isaac Newton"));
                classRepo.save(new ClassModule(null, "Artificial Intelligence", "Dr. Marvin Minsky"));
            }
        };
    }
}
