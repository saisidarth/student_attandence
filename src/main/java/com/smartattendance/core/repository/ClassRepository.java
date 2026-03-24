package com.smartattendance.core.repository;

import com.smartattendance.core.entity.ClassModule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<ClassModule, Long> {
}
